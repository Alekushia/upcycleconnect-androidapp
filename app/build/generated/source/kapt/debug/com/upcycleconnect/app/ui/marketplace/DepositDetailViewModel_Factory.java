package com.upcycleconnect.app.ui.marketplace;

import com.upcycleconnect.app.data.repository.MarketplaceRepository;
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
public final class DepositDetailViewModel_Factory implements Factory<DepositDetailViewModel> {
  private final Provider<MarketplaceRepository> repositoryProvider;

  public DepositDetailViewModel_Factory(Provider<MarketplaceRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public DepositDetailViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static DepositDetailViewModel_Factory create(
      Provider<MarketplaceRepository> repositoryProvider) {
    return new DepositDetailViewModel_Factory(repositoryProvider);
  }

  public static DepositDetailViewModel newInstance(MarketplaceRepository repository) {
    return new DepositDetailViewModel(repository);
  }
}
