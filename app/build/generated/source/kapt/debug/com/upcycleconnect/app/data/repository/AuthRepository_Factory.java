package com.upcycleconnect.app.data.repository;

import com.upcycleconnect.app.data.api.ApiService;
import com.upcycleconnect.app.data.local.TokenDataStore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class AuthRepository_Factory implements Factory<AuthRepository> {
  private final Provider<ApiService> apiProvider;

  private final Provider<TokenDataStore> tokenDataStoreProvider;

  private final Provider<NotificationsRepository> notificationsRepositoryProvider;

  public AuthRepository_Factory(Provider<ApiService> apiProvider,
      Provider<TokenDataStore> tokenDataStoreProvider,
      Provider<NotificationsRepository> notificationsRepositoryProvider) {
    this.apiProvider = apiProvider;
    this.tokenDataStoreProvider = tokenDataStoreProvider;
    this.notificationsRepositoryProvider = notificationsRepositoryProvider;
  }

  @Override
  public AuthRepository get() {
    return newInstance(apiProvider.get(), tokenDataStoreProvider.get(), notificationsRepositoryProvider.get());
  }

  public static AuthRepository_Factory create(Provider<ApiService> apiProvider,
      Provider<TokenDataStore> tokenDataStoreProvider,
      Provider<NotificationsRepository> notificationsRepositoryProvider) {
    return new AuthRepository_Factory(apiProvider, tokenDataStoreProvider, notificationsRepositoryProvider);
  }

  public static AuthRepository newInstance(ApiService api, TokenDataStore tokenDataStore,
      NotificationsRepository notificationsRepository) {
    return new AuthRepository(api, tokenDataStore, notificationsRepository);
  }
}
