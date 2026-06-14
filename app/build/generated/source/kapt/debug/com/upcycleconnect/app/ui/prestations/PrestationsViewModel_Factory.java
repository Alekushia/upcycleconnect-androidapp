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
public final class PrestationsViewModel_Factory implements Factory<PrestationsViewModel> {
  private final Provider<PrestationRepository> repositoryProvider;

  public PrestationsViewModel_Factory(Provider<PrestationRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public PrestationsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static PrestationsViewModel_Factory create(
      Provider<PrestationRepository> repositoryProvider) {
    return new PrestationsViewModel_Factory(repositoryProvider);
  }

  public static PrestationsViewModel newInstance(PrestationRepository repository) {
    return new PrestationsViewModel(repository);
  }
}
