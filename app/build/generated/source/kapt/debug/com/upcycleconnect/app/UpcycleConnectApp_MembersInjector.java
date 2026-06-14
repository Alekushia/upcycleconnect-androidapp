package com.upcycleconnect.app;

import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;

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
public final class UpcycleConnectApp_MembersInjector implements MembersInjector<UpcycleConnectApp> {
  private final Provider<OkHttpClient> okHttpClientProvider;

  public UpcycleConnectApp_MembersInjector(Provider<OkHttpClient> okHttpClientProvider) {
    this.okHttpClientProvider = okHttpClientProvider;
  }

  public static MembersInjector<UpcycleConnectApp> create(
      Provider<OkHttpClient> okHttpClientProvider) {
    return new UpcycleConnectApp_MembersInjector(okHttpClientProvider);
  }

  @Override
  public void injectMembers(UpcycleConnectApp instance) {
    injectOkHttpClient(instance, okHttpClientProvider.get());
  }

  @InjectedFieldSignature("com.upcycleconnect.app.UpcycleConnectApp.okHttpClient")
  public static void injectOkHttpClient(UpcycleConnectApp instance, OkHttpClient okHttpClient) {
    instance.okHttpClient = okHttpClient;
  }
}
