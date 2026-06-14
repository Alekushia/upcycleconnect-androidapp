package com.upcycleconnect.app.data.repository;

import com.upcycleconnect.app.data.api.ApiService;
import com.upcycleconnect.app.data.model.MessageDto;
import com.upcycleconnect.app.data.model.SendMessageRequest;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\fJ$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/upcycleconnect/app/data/repository/MessagesRepository;", "", "api", "Lcom/upcycleconnect/app/data/api/ApiService;", "<init>", "(Lcom/upcycleconnect/app/data/api/ApiService;)V", "getMessages", "Lcom/upcycleconnect/app/data/repository/ApiResult;", "", "Lcom/upcycleconnect/app/data/model/MessageDto;", "reservationId", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendMessage", "content", "", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class MessagesRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.upcycleconnect.app.data.api.ApiService api = null;
    
    @javax.inject.Inject()
    public MessagesRepository(@org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.data.api.ApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMessages(int reservationId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<? extends java.util.List<com.upcycleconnect.app.data.model.MessageDto>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object sendMessage(int reservationId, @org.jetbrains.annotations.NotNull()
    java.lang.String content, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.upcycleconnect.app.data.repository.ApiResult<com.upcycleconnect.app.data.model.MessageDto>> $completion) {
        return null;
    }
}