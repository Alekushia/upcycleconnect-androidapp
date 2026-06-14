package com.upcycleconnect.app.ui.prestations;

import com.upcycleconnect.app.data.repository.MarketplaceRepository;
import com.upcycleconnect.app.data.repository.PrestationRepository;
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
public final class CreateEditPrestationViewModel_Factory implements Factory<CreateEditPrestationViewModel> {
  private final Provider<PrestationRepository> prestationRepositoryProvider;

  private final Provider<MarketplaceRepository> marketplaceRepositoryProvider;

  public CreateEditPrestationViewModel_Factory(
      Provider<PrestationRepository> prestationRepositoryProvider,
      Provider<MarketplaceRepository> marketplaceRepositoryProvider) {
    this.prestationRepositoryProvider = prestationRepositoryProvider;
    this.marketplaceRepositoryProvider = marketplaceRepositoryProvider;
  }

  @Override
  public CreateEditPrestationViewModel get() {
    return newInstance(prestationRepositoryProvider.get(), marketplaceRepositoryProvider.get());
  }

  public static CreateEditPrestationViewModel_Factory create(
      Provider<PrestationRepository> prestationRepositoryProvider,
      Provider<MarketplaceRepository> marketplaceRepositoryProvider) {
    return new CreateEditPrestationViewModel_Factory(prestationRepositoryProvider, marketplaceRepositoryProvider);
  }

  public static CreateEditPrestationViewModel newInstance(PrestationRepository prestationRepository,
      MarketplaceRepository marketplaceRepository) {
    return new CreateEditPrestationViewModel(prestationRepository, marketplaceRepository);
  }
}
