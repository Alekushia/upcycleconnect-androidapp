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
public final class SuivisViewModel_Factory implements Factory<SuivisViewModel> {
  private final Provider<PurchaseRepository> repositoryProvider;

  public SuivisViewModel_Factory(Provider<PurchaseRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SuivisViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static SuivisViewModel_Factory create(Provider<PurchaseRepository> repositoryProvider) {
    return new SuivisViewModel_Factory(repositoryProvider);
  }

  public static SuivisViewModel newInstance(PurchaseRepository repository) {
    return new SuivisViewModel(repository);
  }
}
