package com.chat.tok.repository;

import com.chat.tok.domain.entity.Message;
import com.chat.tok.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface MessageRepository  extends JpaRepository<Message, UUID> {

    Optional<User> findUserById(UUID uuid);
    @Query("""
    SELECT m
    FROM Message m
    WHERE
        (m.sender.id = :user1 AND m.receiver.id = :user2)
        OR
        (m.sender.id = :user2 AND m.receiver.id = :user1)
    ORDER BY m.timestamp ASC
    """)
    List<Message> findConversation(@Param("user1") UUID user1Id, @Param("user2") UUID user2Id);

}
