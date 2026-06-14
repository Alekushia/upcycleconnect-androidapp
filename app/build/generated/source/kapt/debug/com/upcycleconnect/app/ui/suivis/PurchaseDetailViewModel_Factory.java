package com.upcycleconnect.app.ui.suivis;

import com.upcycleconnect.app.data.repository.PurchaseRepository;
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
public final class PurchaseDetailViewModel_Factory implements Factory<PurchaseDetailViewModel> {
  private final Provider<PurchaseRepository> repositoryProvider;

  public PurchaseDetailViewModel_Factory(Provider<PurchaseRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public PurchaseDetailViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static PurchaseDetailViewModel_Factory create(
      Provider<PurchaseRepository> repositoryProvider) {
    return new PurchaseDetailViewModel_Factory(repositoryProvider);
  }

  public static PurchaseDetailViewModel newInstance(PurchaseRepository repository) {
    return new PurchaseDetailViewModel(repository);
  }
}
