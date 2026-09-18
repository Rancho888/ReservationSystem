package com.example.reservationsystem.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.reservationsystem.data.model.Address;
import com.example.reservationsystem.data.model.OrderRecord;
import com.example.reservationsystem.data.model.User;

import java.util.List;

@Dao
public interface UserDao {

    // ==================== 用户 ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertUser(User user);

    @Update
    void updateUser(User user);

    @Query("SELECT * FROM users WHERE username = :username AND password = :password LIMIT 1")
    User login(String username, String password);

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    User getUserByUsername(String username);

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    User getUserById(long id);

    @Query("UPDATE users SET password = :newPassword WHERE username = :username")
    int updatePassword(String username, String newPassword);

    @Query("UPDATE users SET address = :address WHERE id = :userId")
    void updateAddress(long userId, String address);

    @Query("UPDATE users SET avatar = :avatar WHERE id = :userId")
    void updateAvatar(long userId, String avatar);

    @Query("UPDATE users SET phone = :phone WHERE id = :userId")
    void updatePhone(long userId, String phone);

    // ==================== 地址管理 ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertAddress(Address address);

    @Update
    void updateAddressEntity(Address address);

    @Delete
    void deleteAddress(Address address);

    @Query("SELECT * FROM addresses WHERE userId = :userId ORDER BY id ASC")
    List<Address> getAddressesByUser(long userId);

    @Query("SELECT * FROM addresses WHERE id = :id LIMIT 1")
    Address getAddressById(long id);

    // ==================== 订单记录 ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertOrder(OrderRecord order);

    @Query("SELECT * FROM order_records WHERE userId = :userId ORDER BY createTime DESC")
    LiveData<List<OrderRecord>> getOrdersByUser(long userId);

    @Query("SELECT * FROM order_records WHERE userId = :userId ORDER BY createTime DESC")
    List<OrderRecord> getOrdersByUserList(long userId);

    @Query("UPDATE order_records SET status = :status WHERE id = :orderId")
    void updateOrderStatus(long orderId, String status);
}
