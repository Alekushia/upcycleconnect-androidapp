package com.upcycleconnect.app;

import com.upcycleconnect.app.data.local.TokenDataStore;
import com.upcycleconnect.app.data.repository.AuthRepository;
import com.upcycleconnect.app.data.repository.NotificationsRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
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
public final class MainViewModel_Factory implements Factory<MainViewModel> {
  private final Provider<TokenDataStore> tokenDataStoreProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<NotificationsRepository> notificationsRepositoryProvider;

  public MainViewModel_Factory(Provider<TokenDataStore> tokenDataStoreProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<NotificationsRepository> notificationsRepositoryProvider) {
    this.tokenDataStoreProvider = tokenDataStoreProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.notificationsRepositoryProvider = notificationsRepositoryProvider;
  }

  @Override
  public MainViewModel get() {
    return newInstance(tokenDataStoreProvider.get(), authRepositoryProvider.get(), notificationsRepositoryProvider.get());
  }

  public static MainViewModel_Factory create(Provider<TokenDataStore> tokenDataStoreProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<NotificationsRepository> notificationsRepositoryProvider) {
    return new MainViewModel_Factory(tokenDataStoreProvider, authRepositoryProvider, notificationsRepositoryProvider);
  }

  public static MainViewModel newInstance(TokenDataStore tokenDataStore,
      AuthRepository authRepository, NotificationsRepository notificationsRepository) {
    return new MainViewModel(tokenDataStore, authRepository, notificationsRepository);
  }
}
