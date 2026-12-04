package com.example.lovable_clone.dto.chat;

import com.example.lovable_clone.entity.ChatSession;
import com.example.lovable_clone.enums.MessageRole;

import java.time.Instant;
import java.util.List;

public record ChatResponse(Long id,
                           ChatSession chatSession,
                           MessageRole role,
                           List<ChatEvent> events,
                           String content,
                           Integer tokensUsed,
                           Instant createdAt){
}
