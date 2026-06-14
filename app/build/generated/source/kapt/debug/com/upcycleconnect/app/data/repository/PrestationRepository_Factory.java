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
public final class PrestationRepository_Factory implements Factory<PrestationRepository> {
  private final Provider<ApiService> apiProvider;

  public PrestationRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public PrestationRepository get() {
    return newInstance(apiProvider.get());
  }

  public static PrestationRepository_Factory create(Provider<ApiService> apiProvider) {
    return new PrestationRepository_Factory(apiProvider);
  }

  public static PrestationRepository newInstance(ApiService api) {
    return new PrestationRepository(api);
  }
}
