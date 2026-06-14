package com.upcycleconnect.app;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.gson.Gson;
import com.upcycleconnect.app.data.api.ApiService;
import com.upcycleconnect.app.data.api.AuthInterceptor;
import com.upcycleconnect.app.data.local.TokenDataStore;
import com.upcycleconnect.app.data.repository.AuthRepository;
import com.upcycleconnect.app.data.repository.MarketplaceRepository;
import com.upcycleconnect.app.data.repository.NotificationsRepository;
import com.upcycleconnect.app.data.repository.PrestationRepository;
import com.upcycleconnect.app.data.repository.ProfileRepository;
import com.upcycleconnect.app.data.repository.PurchaseRepository;
import com.upcycleconnect.app.di.AppModule_ProvideAppContextFactory;
import com.upcycleconnect.app.di.AppModule_ProvideGsonFactory;
import com.upcycleconnect.app.di.NetworkModule_ProvideApiServiceFactory;
import com.upcycleconnect.app.di.NetworkModule_ProvideLoggingInterceptorFactory;
import com.upcycleconnect.app.di.NetworkModule_ProvideOkHttpClientFactory;
import com.upcycleconnect.app.di.NetworkModule_ProvideRetrofitFactory;
import com.upcycleconnect.app.ui.auth.AuthViewModel;
import com.upcycleconnect.app.ui.auth.AuthViewModel_HiltModules;
import com.upcycleconnect.app.ui.auth.AuthViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.upcycleconnect.app.ui.auth.AuthViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.upcycleconnect.app.ui.marketplace.DepositDetailViewModel;
import com.upcycleconnect.app.ui.marketplace.DepositDetailViewModel_HiltModules;
import com.upcycleconnect.app.ui.marketplace.DepositDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.upcycleconnect.app.ui.marketplace.DepositDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.upcycleconnect.app.ui.marketplace.FavoritesViewModel;
import com.upcycleconnect.app.ui.marketplace.FavoritesViewModel_HiltModules;
import com.upcycleconnect.app.ui.marketplace.FavoritesViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.upcycleconnect.app.ui.marketplace.FavoritesViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.upcycleconnect.app.ui.marketplace.MarketplaceViewModel;
import com.upcycleconnect.app.ui.marketplace.MarketplaceViewModel_HiltModules;
import com.upcycleconnect.app.ui.marketplace.MarketplaceViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.upcycleconnect.app.ui.marketplace.MarketplaceViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.upcycleconnect.app.ui.prestations.CreateEditPrestationViewModel;
import com.upcycleconnect.app.ui.prestations.CreateEditPrestationViewModel_HiltModules;
import com.upcycleconnect.app.ui.prestations.CreateEditPrestationViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.upcycleconnect.app.ui.prestations.CreateEditPrestationViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.upcycleconnect.app.ui.prestations.PrestationDetailViewModel;
import com.upcycleconnect.app.ui.prestations.PrestationDetailViewModel_HiltModules;
import com.upcycleconnect.app.ui.prestations.PrestationDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.upcycleconnect.app.ui.prestations.PrestationDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.upcycleconnect.app.ui.prestations.PrestationsViewModel;
import com.upcycleconnect.app.ui.prestations.PrestationsViewModel_HiltModules;
import com.upcycleconnect.app.ui.prestations.PrestationsViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.upcycleconnect.app.ui.prestations.PrestationsViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.upcycleconnect.app.ui.profile.ProfileViewModel;
import com.upcycleconnect.app.ui.profile.ProfileViewModel_HiltModules;
import com.upcycleconnect.app.ui.profile.ProfileViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.upcycleconnect.app.ui.profile.ProfileViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.upcycleconnect.app.ui.suivis.PurchaseDetailViewModel;
import com.upcycleconnect.app.ui.suivis.PurchaseDetailViewModel_HiltModules;
import com.upcycleconnect.app.ui.suivis.PurchaseDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.upcycleconnect.app.ui.suivis.PurchaseDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.upcycleconnect.app.ui.suivis.SuivisViewModel;
import com.upcycleconnect.app.ui.suivis.SuivisViewModel_HiltModules;
import com.upcycleconnect.app.ui.suivis.SuivisViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.upcycleconnect.app.ui.suivis.SuivisViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;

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
public final class DaggerUpcycleConnectApp_HiltComponents_SingletonC {
  private DaggerUpcycleConnectApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public UpcycleConnectApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements UpcycleConnectApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public UpcycleConnectApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements UpcycleConnectApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public UpcycleConnectApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements UpcycleConnectApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public UpcycleConnectApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements UpcycleConnectApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public UpcycleConnectApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements UpcycleConnectApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public UpcycleConnectApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements UpcycleConnectApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public UpcycleConnectApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements UpcycleConnectApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public UpcycleConnectApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends UpcycleConnectApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends UpcycleConnectApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    FragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends UpcycleConnectApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends UpcycleConnectApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    ActivityCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity arg0) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(11).put(AuthViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, AuthViewModel_HiltModules.KeyModule.provide()).put(CreateEditPrestationViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, CreateEditPrestationViewModel_HiltModules.KeyModule.provide()).put(DepositDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DepositDetailViewModel_HiltModules.KeyModule.provide()).put(FavoritesViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, FavoritesViewModel_HiltModules.KeyModule.provide()).put(MainViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, MainViewModel_HiltModules.KeyModule.provide()).put(MarketplaceViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, MarketplaceViewModel_HiltModules.KeyModule.provide()).put(PrestationDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, PrestationDetailViewModel_HiltModules.KeyModule.provide()).put(PrestationsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, PrestationsViewModel_HiltModules.KeyModule.provide()).put(ProfileViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ProfileViewModel_HiltModules.KeyModule.provide()).put(PurchaseDetailViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, PurchaseDetailViewModel_HiltModules.KeyModule.provide()).put(SuivisViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, SuivisViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }
  }

  private static final class ViewModelCImpl extends UpcycleConnectApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    Provider<AuthViewModel> authViewModelProvider;

    Provider<CreateEditPrestationViewModel> createEditPrestationViewModelProvider;

    Provider<DepositDetailViewModel> depositDetailViewModelProvider;

    Provider<FavoritesViewModel> favoritesViewModelProvider;

    Provider<MainViewModel> mainViewModelProvider;

    Provider<MarketplaceViewModel> marketplaceViewModelProvider;

    Provider<PrestationDetailViewModel> prestationDetailViewModelProvider;

    Provider<PrestationsViewModel> prestationsViewModelProvider;

    Provider<ProfileViewModel> profileViewModelProvider;

    Provider<PurchaseDetailViewModel> purchaseDetailViewModelProvider;

    Provider<SuivisViewModel> suivisViewModelProvider;

    ViewModelCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        SavedStateHandle savedStateHandleParam, ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.createEditPrestationViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.depositDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.favoritesViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.mainViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.marketplaceViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.prestationDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.prestationsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.purchaseDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.suivisViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(11).put(AuthViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (authViewModelProvider))).put(CreateEditPrestationViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (createEditPrestationViewModelProvider))).put(DepositDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (depositDetailViewModelProvider))).put(FavoritesViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (favoritesViewModelProvider))).put(MainViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (mainViewModelProvider))).put(MarketplaceViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (marketplaceViewModelProvider))).put(PrestationDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (prestationDetailViewModelProvider))).put(PrestationsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (prestationsViewModelProvider))).put(ProfileViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (profileViewModelProvider))).put(PurchaseDetailViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (purchaseDetailViewModelProvider))).put(SuivisViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (suivisViewModelProvider))).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.upcycleconnect.app.ui.auth.AuthViewModel
          return (T) new AuthViewModel(singletonCImpl.authRepositoryProvider.get());

          case 1: // com.upcycleconnect.app.ui.prestations.CreateEditPrestationViewModel
          return (T) new CreateEditPrestationViewModel(singletonCImpl.prestationRepositoryProvider.get(), singletonCImpl.marketplaceRepositoryProvider.get());

          case 2: // com.upcycleconnect.app.ui.marketplace.DepositDetailViewModel
          return (T) new DepositDetailViewModel(singletonCImpl.marketplaceRepositoryProvider.get());

          case 3: // com.upcycleconnect.app.ui.marketplace.FavoritesViewModel
          return (T) new FavoritesViewModel(singletonCImpl.marketplaceRepositoryProvider.get());

          case 4: // com.upcycleconnect.app.MainViewModel
          return (T) new MainViewModel(singletonCImpl.tokenDataStoreProvider.get(), singletonCImpl.authRepositoryProvider.get(), singletonCImpl.notificationsRepositoryProvider.get());

          case 5: // com.upcycleconnect.app.ui.marketplace.MarketplaceViewModel
          return (T) new MarketplaceViewModel(singletonCImpl.marketplaceRepositoryProvider.get());

          case 6: // com.upcycleconnect.app.ui.prestations.PrestationDetailViewModel
          return (T) new PrestationDetailViewModel(singletonCImpl.prestationRepositoryProvider.get());

          case 7: // com.upcycleconnect.app.ui.prestations.PrestationsViewModel
          return (T) new PrestationsViewModel(singletonCImpl.prestationRepositoryProvider.get());

          case 8: // com.upcycleconnect.app.ui.profile.ProfileViewModel
          return (T) new ProfileViewModel(singletonCImpl.profileRepositoryProvider.get(), singletonCImpl.authRepositoryProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 9: // com.upcycleconnect.app.ui.suivis.PurchaseDetailViewModel
          return (T) new PurchaseDetailViewModel(singletonCImpl.purchaseRepositoryProvider.get());

          case 10: // com.upcycleconnect.app.ui.suivis.SuivisViewModel
          return (T) new SuivisViewModel(singletonCImpl.purchaseRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends UpcycleConnectApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends UpcycleConnectApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends UpcycleConnectApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    Provider<Context> provideAppContextProvider;

    Provider<Gson> provideGsonProvider;

    Provider<TokenDataStore> tokenDataStoreProvider;

    Provider<AuthInterceptor> authInterceptorProvider;

    Provider<HttpLoggingInterceptor> provideLoggingInterceptorProvider;

    Provider<OkHttpClient> provideOkHttpClientProvider;

    Provider<Retrofit> provideRetrofitProvider;

    Provider<ApiService> provideApiServiceProvider;

    Provider<NotificationsRepository> notificationsRepositoryProvider;

    Provider<AuthRepository> authRepositoryProvider;

    Provider<PrestationRepository> prestationRepositoryProvider;

    Provider<MarketplaceRepository> marketplaceRepositoryProvider;

    Provider<ProfileRepository> profileRepositoryProvider;

    Provider<PurchaseRepository> purchaseRepositoryProvider;

    SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideAppContextProvider = DoubleCheck.provider(new SwitchingProvider<Context>(singletonCImpl, 3));
      this.provideGsonProvider = DoubleCheck.provider(new SwitchingProvider<Gson>(singletonCImpl, 4));
      this.tokenDataStoreProvider = DoubleCheck.provider(new SwitchingProvider<TokenDataStore>(singletonCImpl, 2));
      this.authInterceptorProvider = DoubleCheck.provider(new SwitchingProvider<AuthInterceptor>(singletonCImpl, 1));
      this.provideLoggingInterceptorProvider = DoubleCheck.provider(new SwitchingProvider<HttpLoggingInterceptor>(singletonCImpl, 5));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 0));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 8));
      this.provideApiServiceProvider = DoubleCheck.provider(new SwitchingProvider<ApiService>(singletonCImpl, 7));
      this.notificationsRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<NotificationsRepository>(singletonCImpl, 9));
      this.authRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepository>(singletonCImpl, 6));
      this.prestationRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<PrestationRepository>(singletonCImpl, 10));
      this.marketplaceRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<MarketplaceRepository>(singletonCImpl, 11));
      this.profileRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ProfileRepository>(singletonCImpl, 12));
      this.purchaseRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<PurchaseRepository>(singletonCImpl, 13));
    }

    @Override
    public void injectUpcycleConnectApp(UpcycleConnectApp arg0) {
      injectUpcycleConnectApp2(arg0);
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    @CanIgnoreReturnValue
    private UpcycleConnectApp injectUpcycleConnectApp2(UpcycleConnectApp instance) {
      UpcycleConnectApp_MembersInjector.injectOkHttpClient(instance, provideOkHttpClientProvider.get());
      return instance;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // okhttp3.OkHttpClient
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient(singletonCImpl.authInterceptorProvider.get(), singletonCImpl.provideLoggingInterceptorProvider.get());

          case 1: // com.upcycleconnect.app.data.api.AuthInterceptor
          return (T) new AuthInterceptor(singletonCImpl.tokenDataStoreProvider.get());

          case 2: // com.upcycleconnect.app.data.local.TokenDataStore
          return (T) new TokenDataStore(singletonCImpl.provideAppContextProvider.get(), singletonCImpl.provideGsonProvider.get());

          case 3: // android.content.Context
          return (T) AppModule_ProvideAppContextFactory.provideAppContext(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 4: // com.google.gson.Gson
          return (T) AppModule_ProvideGsonFactory.provideGson();

          case 5: // okhttp3.logging.HttpLoggingInterceptor
          return (T) NetworkModule_ProvideLoggingInterceptorFactory.provideLoggingInterceptor();

          case 6: // com.upcycleconnect.app.data.repository.AuthRepository
          return (T) new AuthRepository(singletonCImpl.provideApiServiceProvider.get(), singletonCImpl.tokenDataStoreProvider.get(), singletonCImpl.notificationsRepositoryProvider.get());

          case 7: // com.upcycleconnect.app.data.api.ApiService
          return (T) NetworkModule_ProvideApiServiceFactory.provideApiService(singletonCImpl.provideRetrofitProvider.get());

          case 8: // retrofit2.Retrofit
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get(), singletonCImpl.provideGsonProvider.get());

          case 9: // com.upcycleconnect.app.data.repository.NotificationsRepository
          return (T) new NotificationsRepository(singletonCImpl.provideApiServiceProvider.get());

          case 10: // com.upcycleconnect.app.data.repository.PrestationRepository
          return (T) new PrestationRepository(singletonCImpl.provideApiServiceProvider.get());

          case 11: // com.upcycleconnect.app.data.repository.MarketplaceRepository
          return (T) new MarketplaceRepository(singletonCImpl.provideApiServiceProvider.get());

          case 12: // com.upcycleconnect.app.data.repository.ProfileRepository
          return (T) new ProfileRepository(singletonCImpl.provideApiServiceProvider.get(), singletonCImpl.tokenDataStoreProvider.get(), singletonCImpl.provideGsonProvider.get());

          case 13: // com.upcycleconnect.app.data.repository.PurchaseRepository
          return (T) new PurchaseRepository(singletonCImpl.provideApiServiceProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
