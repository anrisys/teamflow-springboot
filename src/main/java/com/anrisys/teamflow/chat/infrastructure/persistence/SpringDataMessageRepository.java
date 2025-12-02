package com.anrisys.teamflow.chat.infrastructure.persistence;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anrisys.teamflow.chat.infrastructure.entity.MessageEntity;

public interface SpringDataMessageRepository extends JpaRepository<MessageEntity, UUID> {}
