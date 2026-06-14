package com.upcycleconnect.app.data.local;

import android.content.Context;
import com.google.gson.Gson;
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
public final class TokenDataStore_Factory implements Factory<TokenDataStore> {
  private final Provider<Context> contextProvider;

  private final Provider<Gson> gsonProvider;

  public TokenDataStore_Factory(Provider<Context> contextProvider, Provider<Gson> gsonProvider) {
    this.contextProvider = contextProvider;
    this.gsonProvider = gsonProvider;
  }

  @Override
  public TokenDataStore get() {
    return newInstance(contextProvider.get(), gsonProvider.get());
  }

  public static TokenDataStore_Factory create(Provider<Context> contextProvider,
      Provider<Gson> gsonProvider) {
    return new TokenDataStore_Factory(contextProvider, gsonProvider);
  }

  public static TokenDataStore newInstance(Context context, Gson gson) {
    return new TokenDataStore(context, gson);
  }
}
