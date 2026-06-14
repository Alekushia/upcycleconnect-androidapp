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
public final class MarketplaceRepository_Factory implements Factory<MarketplaceRepository> {
  private final Provider<ApiService> apiProvider;

  public MarketplaceRepository_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public MarketplaceRepository get() {
    return newInstance(apiProvider.get());
  }

  public static MarketplaceRepository_Factory create(Provider<ApiService> apiProvider) {
    return new MarketplaceRepository_Factory(apiProvider);
  }

  public static MarketplaceRepository newInstance(ApiService api) {
    return new MarketplaceRepository(api);
  }
}
