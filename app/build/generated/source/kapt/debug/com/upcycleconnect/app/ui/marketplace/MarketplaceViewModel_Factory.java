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
public final class MarketplaceViewModel_Factory implements Factory<MarketplaceViewModel> {
  private final Provider<MarketplaceRepository> marketplaceRepoProvider;

  public MarketplaceViewModel_Factory(Provider<MarketplaceRepository> marketplaceRepoProvider) {
    this.marketplaceRepoProvider = marketplaceRepoProvider;
  }

  @Override
  public MarketplaceViewModel get() {
    return newInstance(marketplaceRepoProvider.get());
  }

  public static MarketplaceViewModel_Factory create(
      Provider<MarketplaceRepository> marketplaceRepoProvider) {
    return new MarketplaceViewModel_Factory(marketplaceRepoProvider);
  }

  public static MarketplaceViewModel newInstance(MarketplaceRepository marketplaceRepo) {
    return new MarketplaceViewModel(marketplaceRepo);
  }
}
