package com.anrisys.teamflow.chat.infrastructure.persistence;

import java.math.BigInteger;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.anrisys.teamflow.chat.infrastructure.entity.ChatEntity;

public interface SpringDataChatRepository extends JpaRepository<ChatEntity, BigInteger> {
	Optional<ChatEntity> findByPublicId(UUID publicId);
	@Query("SELECT DISTINCT c FROM ChatEntity c " + 
			"JOIN c.participants p1 " + 
			"JOIN c.participants p2 " + 
			"WHERE c.type = 'PERSONAL' " + 
			"AND p1.userId = :user1Id " + 
			"AND p2.userId = :user2Id " + 
			"AND SIZE(c.participants) = 2")
	Optional<ChatEntity> findPersonalChatBetweenUsers(
			@Param("user1Id") UUID user1Id,
			@Param("user2Id") UUID user2Id
	);
}
