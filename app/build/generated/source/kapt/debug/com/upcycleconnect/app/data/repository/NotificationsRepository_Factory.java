package com.upcycleconnect.app.data.repository;

import com.upcycleconnect.app.data.api.ApiService;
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
public final class NotificationsRepository_Factory implements Factory<NotificationsRepository> {
  private final Provider<ApiService> apiProvider;

  public NotificationsRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public NotificationsRepository get() {
    return newInstance(apiProvider.get());
  }

  public static NotificationsRepository_Factory create(Provider<ApiService> apiProvider) {
    return new NotificationsRepository_Factory(apiProvider);
  }

  public static NotificationsRepository newInstance(ApiService api) {
    return new NotificationsRepository(api);
  }
}
