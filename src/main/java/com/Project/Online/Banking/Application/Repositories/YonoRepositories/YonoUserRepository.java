package com.Project.Online.Banking.Application.Repositories.YonoRepositories;

import com.Project.Online.Banking.Application.Models.YonoModels.YonoUser;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface YonoUserRepository extends JpaRepository<YonoUser, String> {
    Optional<YonoUser> findByUsername(String username);
    Optional<YonoUser> findByCustomerId(String customerId);
    boolean existsByUsername(String username);
    boolean existsByCustomerId(String customerId);

    @Query("SELECT y.customerId FROM YonoUser y WHERE y.username = :username")
    String findCustomerIdByUsername(@Param("username") String username);

    @Query("SELECT y.id FROM YonoUser y WHERE y.username = :username")
    String findYonoIdByUsername(@Param("username") String username);

    @Modifying
    @Transactional
    @Query("UPDATE YonoUser a SET a.password = :password WHERE a.username = :username")
    void updatePasswordByUsername(@Param("username") String username, @Param("password") String password);

    @Query("SELECT y.password FROM YonoUser y WHERE y.username = :username")
    String getPassword(@Param("username") String username);

    @Query("SELECT y.mpin FROM YonoUser y WHERE y.username = :username")
    String getMpin(@Param("username") String username);

    @Modifying
    @Transactional
    @Query("UPDATE YonoUser a SET a.mpin = :mpin WHERE a.username = :username")
    void updateMpinByUsername(@Param("username") String username, @Param("mpin") String mpin);
}