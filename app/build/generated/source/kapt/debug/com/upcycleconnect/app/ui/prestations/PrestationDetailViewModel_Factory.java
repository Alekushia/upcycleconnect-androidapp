package com.upcycleconnect.app.ui.prestations;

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
public final class PrestationDetailViewModel_Factory implements Factory<PrestationDetailViewModel> {
  private final Provider<PrestationRepository> repositoryProvider;

  public PrestationDetailViewModel_Factory(Provider<PrestationRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public PrestationDetailViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static PrestationDetailViewModel_Factory create(
      Provider<PrestationRepository> repositoryProvider) {
    return new PrestationDetailViewModel_Factory(repositoryProvider);
  }

  public static PrestationDetailViewModel newInstance(PrestationRepository repository) {
    return new PrestationDetailViewModel(repository);
  }
}
