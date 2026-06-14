package com.upcycleconnect.app.data.repository;

import com.google.gson.Gson;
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
public final class ProfileRepository_Factory implements Factory<ProfileRepository> {
  private final Provider<ApiService> apiProvider;

  private final Provider<TokenDataStore> tokenDataStoreProvider;

  private final Provider<Gson> gsonProvider;

  public ProfileRepository_Factory(Provider<ApiService> apiProvider,
      Provider<TokenDataStore> tokenDataStoreProvider, Provider<Gson> gsonProvider) {
    this.apiProvider = apiProvider;
    this.tokenDataStoreProvider = tokenDataStoreProvider;
    this.gsonProvider = gsonProvider;
  }

  @Override
  public ProfileRepository get() {
    return newInstance(apiProvider.get(), tokenDataStoreProvider.get(), gsonProvider.get());
  }

  public static ProfileRepository_Factory create(Provider<ApiService> apiProvider,
      Provider<TokenDataStore> tokenDataStoreProvider, Provider<Gson> gsonProvider) {
    return new ProfileRepository_Factory(apiProvider, tokenDataStoreProvider, gsonProvider);
  }

  public static ProfileRepository newInstance(ApiService api, TokenDataStore tokenDataStore,
      Gson gson) {
    return new ProfileRepository(api, tokenDataStore, gson);
  }
}
