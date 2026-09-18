package com.example.reservationsystem.data.repository;

import com.example.reservationsystem.R;
import com.example.reservationsystem.data.model.MenuItem;
import com.example.reservationsystem.data.model.Shop;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MockDataRepository {

    private MockDataRepository() {}

    public static List<Shop> getShops() {
        return Arrays.asList(
            new Shop(1, "老王麻辣烫", R.drawable.shop_wang_malatiao, 1586, 20.0, 3.0,
                    "约30分钟", "本店使用新鲜食材，每日现做，欢迎品尝！麻辣烫底料秘制配方，香辣过瘾。",
                    "福利", "新用户首单立减5元", getMenuItems(1)),
            new Shop(2, "小李黄焖鸡米饭", R.drawable.shop_li_huangmenji, 2368, 15.0, 2.0,
                    "约25分钟", "正宗山东黄焖鸡，选用优质鸡腿肉，搭配秘制酱料，米饭免费加！",
                    "福利", "满30减5，满50减10", getMenuItems(2)),
            new Shop(3, "阿强煲仔饭", R.drawable.shop_qiang_baozai, 3201, 25.0, 4.0,
                    "约35分钟", "传统广式煲仔饭，明火煲制，锅巴香脆，食材新鲜。每日限量供应！",
                    "福利", "好评返现3元红包", getMenuItems(3)),
            new Shop(4, "张姐水饺馆", R.drawable.shop_zhang_jiaozi, 4520, 18.0, 2.5,
                    "约20分钟", "手工水饺，皮薄馅大！猪肉白菜、韭菜鸡蛋、三鲜等多种口味任选。",
                    "福利", "买二送一活动进行中", getMenuItems(4)),
            new Shop(5, "一品烧烤", R.drawable.shop_yipin_bbq, 1890, 30.0, 5.0,
                    "约40分钟", "炭火烧烤，秘制酱料，新鲜食材每日采购。营业时间：17:00-凌晨2:00。",
                    "福利", "夜宵时段满50减8", getMenuItems(5)),
            new Shop(6, "阿香米线", R.drawable.shop_axiang_mixian, 2780, 16.0, 2.0,
                    "约22分钟", "云南过桥米线，汤底熬制8小时以上，鲜美浓郁，配料丰富。",
                    "福利", "加1元换购卤蛋", getMenuItems(6)),
            new Shop(7, "老刘卤味馆", R.drawable.shop_liu_luwei, 3156, 22.0, 3.0,
                    "约28分钟", "传统卤味世家，百年老卤配方，每日新鲜卤制，香醇入味，回味无穷！",
                    "福利", "满40减8，卤味拼盘特惠", getMenuItems(7)),
            new Shop(8, "赵记炒饭王", R.drawable.shop_zhao_friedrice, 5680, 12.0, 1.5,
                    "约15分钟", "猛火现炒，粒粒分明！扬州炒饭、牛肉炒饭，锅气十足，加饭不加价！",
                    "福利", "新客首单立减3元", getMenuItems(8)),
            new Shop(9, "糖水铺子", R.drawable.shop_tangshui_dessert, 4210, 10.0, 2.0,
                    "约18分钟", "地道广式糖水，每日新鲜熬煮，红豆沙、芝麻糊、杨枝甘露，甜蜜暖心！",
                    "福利", "第二份半价", getMenuItems(9)),
            new Shop(10, "韩式炸鸡屋", R.drawable.shop_korean_chicken, 3980, 28.0, 4.0,
                    "约32分钟", "正宗韩式炸鸡，现点现炸！甜辣酱、酱油蒜香、芝士拉丝，多种口味任选！",
                    "福利", "满60送可乐2罐", getMenuItems(10))
        );
    }

    public static Shop getShopById(long shopId) {
        for (Shop shop : getShops()) {
            if (shop.getId() == shopId) return shop;
        }
        return null;
    }

    private static List<MenuItem> getMenuItems(long shopId) {
        if (shopId == 1) {
            return Arrays.asList(
                new MenuItem(1, 1, "经典麻辣烫", R.drawable.menu_malatiao_classic, "豆皮、海带、藕片、土豆、粉丝", 526, 18.0, "经典麻辣烫，配料丰富，香辣过瘾"),
                new MenuItem(2, 1, "番茄麻辣烫", R.drawable.menu_malatiao_tomato, "番茄、豆皮、青菜、金针菇、鹌鹑蛋", 389, 20.0, "番茄汤底麻辣烫，酸甜可口"),
                new MenuItem(3, 1, "麻辣拌", R.drawable.menu_malatiao_mix, "宽粉、面筋、豆芽、黄瓜丝、花生碎", 312, 15.0, "干拌麻辣拌，酱香浓郁"),
                new MenuItem(4, 1, "骨汤麻辣烫", R.drawable.menu_malatiao_bone, "猪骨汤底、白菜、豆腐、香菇、午餐肉", 278, 22.0, "骨汤熬制，鲜美滋补"),
                new MenuItem(5, 1, "酸辣粉", R.drawable.menu_malatiao_suanla, "红薯粉、花生、榨菜、香菜、辣椒油", 445, 12.0, "正宗重庆酸辣粉，酸辣爽口")
            );
        } else if (shopId == 2) {
            return Arrays.asList(
                new MenuItem(6, 2, "经典黄焖鸡米饭", R.drawable.menu_huangmenji_classic, "鸡腿肉、土豆、青椒、香菇", 823, 22.0, "经典口味黄焖鸡，配米饭"),
                new MenuItem(7, 2, "微辣黄焖鸡米饭", R.drawable.menu_huangmenji_mildspicy, "鸡腿肉、土豆、干辣椒、青椒", 567, 22.0, "微辣口味，鲜香入味"),
                new MenuItem(8, 2, "黄焖排骨饭", R.drawable.menu_huangmenji_ribs, "猪小排、土豆、香菇、青椒", 456, 28.0, "黄焖排骨，肉质鲜嫩"),
                new MenuItem(9, 2, "黄焖茄子饭", R.drawable.menu_huangmenji_eggplant, "茄子、土豆、青椒、蒜", 234, 16.0, "素食黄焖茄子，美味健康")
            );
        } else if (shopId == 3) {
            return Arrays.asList(
                new MenuItem(10, 3, "腊味煲仔饭", R.drawable.menu_baozai_cured, "腊肠、腊肉、米饭、青菜", 678, 28.0, "经典广式腊味煲仔饭"),
                new MenuItem(11, 3, "排骨煲仔饭", R.drawable.menu_baozai_ribs, "排骨、豆豉、米饭、青菜", 534, 32.0, "豉汁排骨煲仔饭"),
                new MenuItem(12, 3, "滑鸡煲仔饭", R.drawable.menu_baozai_chicken, "鸡腿肉、香菇、红枣、米饭", 445, 26.0, "香菇滑鸡煲仔饭"),
                new MenuItem(13, 3, "牛肉煲仔饭", R.drawable.menu_baozai_beef, "牛肉、洋葱、米饭、青菜", 312, 35.0, "黑椒牛肉煲仔饭")
            );
        } else if (shopId == 4) {
            return Arrays.asList(
                new MenuItem(14, 4, "猪肉白菜水饺", R.drawable.menu_jiaozi_pork, "猪肉、白菜、面粉", 1234, 18.0, "经典猪肉白菜馅，20只/份"),
                new MenuItem(15, 4, "韭菜鸡蛋水饺", R.drawable.menu_jiaozi_chive, "韭菜、鸡蛋、粉丝", 987, 16.0, "韭菜鸡蛋素水饺，20只/份"),
                new MenuItem(16, 4, "三鲜水饺", R.drawable.menu_jiaozi_three, "虾仁、猪肉、韭菜", 756, 24.0, "三鲜水饺，20只/份"),
                new MenuItem(17, 4, "牛肉水饺", R.drawable.menu_jiaozi_beef, "牛肉、大葱", 645, 26.0, "牛肉大葱水饺，20只/份")
            );
        } else if (shopId == 5) {
            return Arrays.asList(
                new MenuItem(18, 5, "烤羊肉串", R.drawable.menu_bbq_lamb, "羊肉、孜然、辣椒", 890, 3.0, "10串/份，鲜嫩多汁"),
                new MenuItem(19, 5, "烤鸡翅", R.drawable.menu_bbq_wings, "鸡翅中、蜜汁酱料", 678, 12.0, "蜜汁烤鸡翅，4只/份"),
                new MenuItem(20, 5, "烤茄子", R.drawable.menu_bbq_eggplant, "茄子、蒜蓉、辣椒", 567, 10.0, "蒜蓉烤茄子，一只"),
                new MenuItem(21, 5, "烤鱼", R.drawable.menu_bbq_fish, "草鱼、豆芽、藕片、辣椒", 234, 48.0, "香辣烤鱼，适合2-3人")
            );
        } else if (shopId == 6) {
            return Arrays.asList(
                new MenuItem(22, 6, "过桥米线", R.drawable.menu_mixian_bridge, "米线、鸡肉片、火腿、鹌鹑蛋、青菜", 678, 25.0, "经典云南过桥米线"),
                new MenuItem(23, 6, "酸汤米线", R.drawable.menu_mixian_sour, "米线、酸菜、肉末、花生", 456, 18.0, "酸爽开胃酸汤米线"),
                new MenuItem(24, 6, "麻辣米线", R.drawable.menu_mixian_spicy, "米线、牛肉、花椒、辣椒", 534, 20.0, "麻辣鲜香牛肉米线"),
                new MenuItem(25, 6, "三鲜米线", R.drawable.menu_mixian_three, "米线、虾仁、鱿鱼、青菜", 312, 22.0, "鲜美三鲜米线")
            );
        } else if (shopId == 7) {
            return Arrays.asList(
                new MenuItem(26, 7, "酱香猪蹄", R.drawable.menu_luwei_porkknuckle, "猪蹄、老卤、八角、桂皮", 456, 28.0, "酱香浓郁，软糯Q弹"),
                new MenuItem(27, 7, "五香牛腱", R.drawable.menu_luwei_beefshank, "牛腱肉、五香卤料、花椒", 534, 32.0, "筋肉分明，越嚼越香"),
                new MenuItem(28, 7, "虎皮凤爪", R.drawable.menu_luwei_chickenfeet, "鸡爪、秘制卤汁、干辣椒", 678, 22.0, "软烂脱骨，香辣入味"),
                new MenuItem(29, 7, "卤味拼盘", R.drawable.menu_luwei_combo, "猪五花、牛肉、豆干、卤蛋", 890, 38.0, "四种卤味一次满足")
            );
        } else if (shopId == 8) {
            return Arrays.asList(
                new MenuItem(30, 8, "扬州炒饭", R.drawable.menu_friedrice_yangzhou, "米饭、虾仁、火腿、青豆、鸡蛋", 1234, 15.0, "经典扬州炒饭，料足味美"),
                new MenuItem(31, 8, "牛肉炒饭", R.drawable.menu_friedrice_beef, "米饭、牛肉片、鸡蛋、葱花", 987, 18.0, "酱香牛肉，粒粒入味"),
                new MenuItem(32, 8, "虾仁炒饭", R.drawable.menu_friedrice_shrimp, "米饭、鲜虾仁、青豆、鸡蛋", 756, 20.0, "鲜嫩虾仁，清爽可口"),
                new MenuItem(33, 8, "腊肠炒饭", R.drawable.menu_friedrice_sausage, "米饭、广式腊肠、鸡蛋、葱花", 645, 16.0, "广式腊味，香气扑鼻")
            );
        } else if (shopId == 9) {
            return Arrays.asList(
                new MenuItem(34, 9, "红豆沙", R.drawable.menu_dessert_redbean, "红豆、莲子、百合、冰糖", 1123, 12.0, "细腻绵密，清甜滋润"),
                new MenuItem(35, 9, "杨枝甘露", R.drawable.menu_dessert_mangosago, "芒果、西柚、西米、椰浆", 890, 18.0, "经典港式，酸甜清爽"),
                new MenuItem(36, 9, "芝麻糊", R.drawable.menu_dessert_sesame, "黑芝麻、糯米、汤圆、冰糖", 678, 14.0, "香浓顺滑，暖胃暖心"),
                new MenuItem(37, 9, "龟苓膏", R.drawable.menu_dessert_guilinggao, "龟板、土茯苓、金银花、蜂蜜", 534, 10.0, "清热降火，Q弹爽口")
            );
        } else if (shopId == 10) {
            return Arrays.asList(
                new MenuItem(38, 10, "甜辣炸鸡", R.drawable.menu_chicken_yangnyeom, "鸡翅根、韩式辣酱、芝麻、花生碎", 890, 32.0, "韩式经典甜辣口味"),
                new MenuItem(39, 10, "蒜香酱油炸鸡", R.drawable.menu_chicken_soygarlic, "鸡腿肉、酱油蒜蓉酱、芝麻", 678, 32.0, "蒜香浓郁，鲜嫩多汁"),
                new MenuItem(40, 10, "芝士炸鸡", R.drawable.menu_chicken_cheese, "鸡胸肉、马苏里拉芝士、面包糠", 567, 36.0, "芝士拉丝，外酥里嫩"),
                new MenuItem(41, 10, "原味脆皮炸鸡", R.drawable.menu_chicken_original, "整鸡块、脆皮裹粉、椒盐", 756, 28.0, "经典原味，金黄酥脆")
            );
        }
        return Collections.emptyList();
    }

    /**
     * 根据用户问题关键词推荐店铺和菜品
     */
    public static List<ShopMenuItemPair> recommendByKeywords(String query) {
        String lowerQuery = query.toLowerCase();
        List<ShopMenuItemPair> results = new ArrayList<>();

        for (Shop shop : getShops()) {
            List<MenuItem> matchedItems = new ArrayList<>();
            for (MenuItem item : shop.getMenuItems()) {
                boolean matched = false;
                // 按空格分割关键词逐个匹配
                String[] keywords = lowerQuery.split("\\s+");
                for (String keyword : keywords) {
                    if (keyword.isEmpty()) continue;
                    if (item.getName().toLowerCase().contains(keyword) ||
                        item.getIngredients().toLowerCase().contains(keyword) ||
                        shop.getName().toLowerCase().contains(keyword)) {
                        matched = true;
                        break;
                    }
                }
                if (matched) {
                    matchedItems.add(item);
                }
            }
            if (!matchedItems.isEmpty()) {
                results.add(new ShopMenuItemPair(shop, matchedItems));
            }
        }

        if (results.isEmpty()) {
            // 返回前3个店铺作为默认推荐
            List<Shop> shops = getShops();
            for (int i = 0; i < Math.min(3, shops.size()); i++) {
                Shop shop = shops.get(i);
                List<MenuItem> topItems = new ArrayList<>();
                List<MenuItem> menuItems = shop.getMenuItems();
                for (int j = 0; j < Math.min(2, menuItems.size()); j++) {
                    topItems.add(menuItems.get(j));
                }
                results.add(new ShopMenuItemPair(shop, topItems));
            }
        }
        return results;
    }

    public static class ShopMenuItemPair {
        public final Shop shop;
        public final List<MenuItem> menuItems;

        public ShopMenuItemPair(Shop shop, List<MenuItem> menuItems) {
            this.shop = shop;
            this.menuItems = menuItems;
        }
    }
}
