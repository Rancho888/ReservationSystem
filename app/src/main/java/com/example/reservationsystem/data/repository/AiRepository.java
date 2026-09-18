package com.example.reservationsystem.data.repository;

import com.example.reservationsystem.BuildConfig;
import com.example.reservationsystem.data.model.QwenMessage;
import com.example.reservationsystem.data.model.QwenRequest;
import com.example.reservationsystem.data.model.QwenResponse;
import com.example.reservationsystem.data.model.Shop;
import com.example.reservationsystem.data.model.MenuItem;
import com.example.reservationsystem.data.network.RetrofitClient;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class AiRepository {

    private AiRepository() {}

    /**
     * 构建AI推荐提示词
     */
    private static String buildPrompt(String userQuery) {
        List<Shop> shops = MockDataRepository.getShops();
        StringBuilder shopInfoList = new StringBuilder();
        for (Shop shop : shops) {
            StringBuilder menuStr = new StringBuilder();
            for (MenuItem item : shop.getMenuItems()) {
                if (menuStr.length() > 0) menuStr.append("；");
                menuStr.append(item.getName())
                       .append("(").append(item.getPrice()).append("元, 配料:").append(item.getIngredients()).append(")");
            }
            shopInfoList.append("店铺").append(shop.getId())
                        .append(": ").append(shop.getName())
                        .append(", 月售").append(shop.getMonthlySales()).append("单")
                        .append(", 起送").append(shop.getMinOrderPrice()).append("元")
                        .append(", 配送费").append(shop.getDeliveryFee()).append("元")
                        .append(", 配送时间").append(shop.getDeliveryTime())
                        .append("。菜单: ").append(menuStr)
                        .append("\n");
        }

        return "你是一个订餐系统的智能推荐助手。以下是当前平台所有店铺和菜品信息：\n\n" +
               shopInfoList + "\n" +
               "用户问题：" + userQuery + "\n\n" +
               "请根据用户的问题，从上述店铺中推荐最合适的店铺和菜品。回复格式要求：\n" +
               "1. 简要说明推荐理由\n" +
               "2. 推荐的具体店铺名称和菜品\n" +
               "3. 如果用户没有明确偏好，推荐热销的店铺\n" +
               "4. 回复友好、简洁，控制在150字以内\n\n" +
               "请直接回复推荐内容，不要重复用户的提问。";
    }

    /**
     * 调用千问AI获取推荐（同步调用，需在后台线程执行）
     */
    public static String getAiRecommendation(String userQuery) {
        try {
            QwenRequest request = new QwenRequest(
                BuildConfig.QWEN_MODEL_NAME,
                Arrays.asList(
                    new QwenMessage("system", "你是一个专业的订餐推荐助手。"),
                    new QwenMessage("user", buildPrompt(userQuery))
                )
            );

            Call<QwenResponse> call = RetrofitClient.qwenApiService.chat(request);
            Response<QwenResponse> response = call.execute();

            if (response.isSuccessful() && response.body() != null) {
                QwenResponse body = response.body();
                String content = body.getContent();
                if (content != null && !content.isEmpty()) {
                    return content;
                } else if (body.getError() != null) {
                    // API返回错误时，使用本地关键词推荐兜底
                    List<MockDataRepository.ShopMenuItemPair> localResult =
                            MockDataRepository.recommendByKeywords(userQuery);
                    return buildLocalRecommendMessage(localResult);
                } else {
                    List<MockDataRepository.ShopMenuItemPair> localResult =
                            MockDataRepository.recommendByKeywords(userQuery);
                    return buildLocalRecommendMessage(localResult);
                }
            } else {
                // HTTP错误，使用本地推荐
                List<MockDataRepository.ShopMenuItemPair> localResult =
                        MockDataRepository.recommendByKeywords(userQuery);
                return buildLocalRecommendMessage(localResult);
            }
        } catch (IOException e) {
            // 网络异常时，使用本地关键词推荐
            List<MockDataRepository.ShopMenuItemPair> localResult =
                    MockDataRepository.recommendByKeywords(userQuery);
            return buildLocalRecommendMessage(localResult);
        }
    }

    private static String buildLocalRecommendMessage(List<MockDataRepository.ShopMenuItemPair> results) {
        if (results.isEmpty()) {
            return "您好！以下是平台热销店铺推荐：老王麻辣烫（月售1586单）、小李黄焖鸡米饭（月售2368单）、张姐水饺馆（月售4520单）。请问您想吃什么类型的呢？";
        }
        StringBuilder sb = new StringBuilder("为您找到以下推荐：\n");
        for (MockDataRepository.ShopMenuItemPair pair : results) {
            sb.append("【").append(pair.shop.getName()).append("】");
            for (MenuItem item : pair.menuItems) {
                sb.append(item.getName()).append("(").append(item.getPrice()).append("元) ");
            }
            sb.append("\n");
        }
        return sb.toString().trim();
    }
}
