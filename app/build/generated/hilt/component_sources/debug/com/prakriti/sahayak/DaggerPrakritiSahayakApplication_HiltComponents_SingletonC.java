package com.prakriti.sahayak;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import aws.sdk.kotlin.services.bedrockruntime.BedrockRuntimeClient;
import com.prakriti.sahayak.data.local.database.AppDatabase;
import com.prakriti.sahayak.data.local.database.CalculationDao;
import com.prakriti.sahayak.data.local.database.FarmerProfileDao;
import com.prakriti.sahayak.data.local.database.TimelineDao;
import com.prakriti.sahayak.data.local.json.RecipeFormulaProvider;
import com.prakriti.sahayak.data.mappers.CalculationMapper;
import com.prakriti.sahayak.data.mappers.FarmerProfileMapper;
import com.prakriti.sahayak.data.mappers.TimelineMapper;
import com.prakriti.sahayak.data.remote.bedrock.BedrockService;
import com.prakriti.sahayak.data.remote.location.LocationService;
import com.prakriti.sahayak.data.remote.speech.SpeechRecognitionService;
import com.prakriti.sahayak.data.remote.speech.TextToSpeechService;
import com.prakriti.sahayak.data.repositories.BedrockRepositoryImpl;
import com.prakriti.sahayak.data.repositories.CalculatorRepositoryImpl;
import com.prakriti.sahayak.data.repositories.OnboardingRepositoryImpl;
import com.prakriti.sahayak.data.repositories.TimelineRepositoryImpl;
import com.prakriti.sahayak.di.DatabaseModule_ProvideAppDatabaseFactory;
import com.prakriti.sahayak.di.DatabaseModule_ProvideCalculationDaoFactory;
import com.prakriti.sahayak.di.DatabaseModule_ProvideFarmerProfileDaoFactory;
import com.prakriti.sahayak.di.DatabaseModule_ProvideTimelineDaoFactory;
import com.prakriti.sahayak.di.NetworkModule_ProvideBedrockRuntimeClientFactory;
import com.prakriti.sahayak.di.SpeechModule_ProvideSpeechRecognitionServiceFactory;
import com.prakriti.sahayak.di.SpeechModule_ProvideTextToSpeechServiceFactory;
import com.prakriti.sahayak.di.UseCaseModule_ProvideRecipeFormulaProviderFactory;
import com.prakriti.sahayak.domain.repositories.BedrockRepository;
import com.prakriti.sahayak.domain.repositories.CalculatorRepository;
import com.prakriti.sahayak.domain.repositories.OnboardingRepository;
import com.prakriti.sahayak.domain.repositories.TimelineRepository;
import com.prakriti.sahayak.domain.usecases.ai.QueryBedrockUseCase;
import com.prakriti.sahayak.domain.usecases.calculator.CalculateJeevamrutUseCase;
import com.prakriti.sahayak.domain.usecases.onboarding.GetFarmerProfileUseCase;
import com.prakriti.sahayak.domain.usecases.onboarding.SaveFarmerProfileUseCase;
import com.prakriti.sahayak.domain.usecases.timeline.GetTimelineUseCase;
import com.prakriti.sahayak.domain.usecases.timeline.UpdateTimelineUseCase;
import com.prakriti.sahayak.presentation.ai.AIQueryViewModel;
import com.prakriti.sahayak.presentation.ai.AIQueryViewModel_HiltModules;
import com.prakriti.sahayak.presentation.ai.AIQueryViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.prakriti.sahayak.presentation.ai.AIQueryViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.prakriti.sahayak.presentation.calculator.CalculatorViewModel;
import com.prakriti.sahayak.presentation.calculator.CalculatorViewModel_HiltModules;
import com.prakriti.sahayak.presentation.calculator.CalculatorViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.prakriti.sahayak.presentation.calculator.CalculatorViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.prakriti.sahayak.presentation.farm.MyFarmViewModel;
import com.prakriti.sahayak.presentation.farm.MyFarmViewModel_HiltModules;
import com.prakriti.sahayak.presentation.farm.MyFarmViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.prakriti.sahayak.presentation.farm.MyFarmViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.prakriti.sahayak.presentation.onboarding.OnboardingViewModel;
import com.prakriti.sahayak.presentation.onboarding.OnboardingViewModel_HiltModules;
import com.prakriti.sahayak.presentation.onboarding.OnboardingViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.prakriti.sahayak.presentation.onboarding.OnboardingViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.prakriti.sahayak.presentation.pest.PestDiseaseViewModel;
import com.prakriti.sahayak.presentation.pest.PestDiseaseViewModel_HiltModules;
import com.prakriti.sahayak.presentation.pest.PestDiseaseViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.prakriti.sahayak.presentation.pest.PestDiseaseViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.prakriti.sahayak.presentation.tasks.DailyTasksViewModel;
import com.prakriti.sahayak.presentation.tasks.DailyTasksViewModel_HiltModules;
import com.prakriti.sahayak.presentation.tasks.DailyTasksViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.prakriti.sahayak.presentation.tasks.DailyTasksViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.prakriti.sahayak.presentation.timeline.TimelineViewModel;
import com.prakriti.sahayak.presentation.timeline.TimelineViewModel_HiltModules;
import com.prakriti.sahayak.presentation.timeline.TimelineViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.prakriti.sahayak.presentation.timeline.TimelineViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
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
public final class DaggerPrakritiSahayakApplication_HiltComponents_SingletonC {
  private DaggerPrakritiSahayakApplication_HiltComponents_SingletonC() {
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

    public PrakritiSahayakApplication_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements PrakritiSahayakApplication_HiltComponents.ActivityRetainedC.Builder {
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
    public PrakritiSahayakApplication_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements PrakritiSahayakApplication_HiltComponents.ActivityC.Builder {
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
    public PrakritiSahayakApplication_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements PrakritiSahayakApplication_HiltComponents.FragmentC.Builder {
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
    public PrakritiSahayakApplication_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements PrakritiSahayakApplication_HiltComponents.ViewWithFragmentC.Builder {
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
    public PrakritiSahayakApplication_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements PrakritiSahayakApplication_HiltComponents.ViewC.Builder {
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
    public PrakritiSahayakApplication_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements PrakritiSahayakApplication_HiltComponents.ViewModelC.Builder {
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
    public PrakritiSahayakApplication_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements PrakritiSahayakApplication_HiltComponents.ServiceC.Builder {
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
    public PrakritiSahayakApplication_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends PrakritiSahayakApplication_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends PrakritiSahayakApplication_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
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

  private static final class ViewCImpl extends PrakritiSahayakApplication_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends PrakritiSahayakApplication_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
      injectMainActivity2(mainActivity);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(7).put(AIQueryViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, AIQueryViewModel_HiltModules.KeyModule.provide()).put(CalculatorViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, CalculatorViewModel_HiltModules.KeyModule.provide()).put(DailyTasksViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, DailyTasksViewModel_HiltModules.KeyModule.provide()).put(MyFarmViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, MyFarmViewModel_HiltModules.KeyModule.provide()).put(OnboardingViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, OnboardingViewModel_HiltModules.KeyModule.provide()).put(PestDiseaseViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, PestDiseaseViewModel_HiltModules.KeyModule.provide()).put(TimelineViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, TimelineViewModel_HiltModules.KeyModule.provide()).build());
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

    private MainActivity injectMainActivity2(MainActivity instance) {
      MainActivity_MembersInjector.injectSpeechRecognitionService(instance, singletonCImpl.provideSpeechRecognitionServiceProvider.get());
      MainActivity_MembersInjector.injectTextToSpeechService(instance, singletonCImpl.provideTextToSpeechServiceProvider.get());
      return instance;
    }
  }

  private static final class ViewModelCImpl extends PrakritiSahayakApplication_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AIQueryViewModel> aIQueryViewModelProvider;

    private Provider<CalculatorViewModel> calculatorViewModelProvider;

    private Provider<DailyTasksViewModel> dailyTasksViewModelProvider;

    private Provider<MyFarmViewModel> myFarmViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<PestDiseaseViewModel> pestDiseaseViewModelProvider;

    private Provider<TimelineViewModel> timelineViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private QueryBedrockUseCase queryBedrockUseCase() {
      return new QueryBedrockUseCase(singletonCImpl.bindBedrockRepositoryProvider.get());
    }

    private CalculateJeevamrutUseCase calculateJeevamrutUseCase() {
      return new CalculateJeevamrutUseCase(singletonCImpl.bindCalculatorRepositoryProvider.get());
    }

    private GetFarmerProfileUseCase getFarmerProfileUseCase() {
      return new GetFarmerProfileUseCase(singletonCImpl.bindOnboardingRepositoryProvider.get());
    }

    private SaveFarmerProfileUseCase saveFarmerProfileUseCase() {
      return new SaveFarmerProfileUseCase(singletonCImpl.bindOnboardingRepositoryProvider.get());
    }

    private LocationService locationService() {
      return new LocationService(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));
    }

    private GetTimelineUseCase getTimelineUseCase() {
      return new GetTimelineUseCase(singletonCImpl.bindTimelineRepositoryProvider.get());
    }

    private UpdateTimelineUseCase updateTimelineUseCase() {
      return new UpdateTimelineUseCase(singletonCImpl.bindTimelineRepositoryProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.aIQueryViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.calculatorViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.dailyTasksViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.myFarmViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.pestDiseaseViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.timelineViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(7).put(AIQueryViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) aIQueryViewModelProvider)).put(CalculatorViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) calculatorViewModelProvider)).put(DailyTasksViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) dailyTasksViewModelProvider)).put(MyFarmViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) myFarmViewModelProvider)).put(OnboardingViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) onboardingViewModelProvider)).put(PestDiseaseViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) pestDiseaseViewModelProvider)).put(TimelineViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) timelineViewModelProvider)).build());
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
          case 0: // com.prakriti.sahayak.presentation.ai.AIQueryViewModel 
          return (T) new AIQueryViewModel(viewModelCImpl.queryBedrockUseCase());

          case 1: // com.prakriti.sahayak.presentation.calculator.CalculatorViewModel 
          return (T) new CalculatorViewModel(viewModelCImpl.calculateJeevamrutUseCase());

          case 2: // com.prakriti.sahayak.presentation.tasks.DailyTasksViewModel 
          return (T) new DailyTasksViewModel();

          case 3: // com.prakriti.sahayak.presentation.farm.MyFarmViewModel 
          return (T) new MyFarmViewModel(viewModelCImpl.getFarmerProfileUseCase(), viewModelCImpl.saveFarmerProfileUseCase());

          case 4: // com.prakriti.sahayak.presentation.onboarding.OnboardingViewModel 
          return (T) new OnboardingViewModel(viewModelCImpl.locationService(), viewModelCImpl.saveFarmerProfileUseCase());

          case 5: // com.prakriti.sahayak.presentation.pest.PestDiseaseViewModel 
          return (T) new PestDiseaseViewModel(singletonCImpl.bindBedrockRepositoryProvider.get());

          case 6: // com.prakriti.sahayak.presentation.timeline.TimelineViewModel 
          return (T) new TimelineViewModel(viewModelCImpl.getTimelineUseCase(), viewModelCImpl.updateTimelineUseCase());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends PrakritiSahayakApplication_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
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

  private static final class ServiceCImpl extends PrakritiSahayakApplication_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends PrakritiSahayakApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<SpeechRecognitionService> provideSpeechRecognitionServiceProvider;

    private Provider<TextToSpeechService> provideTextToSpeechServiceProvider;

    private Provider<BedrockRuntimeClient> provideBedrockRuntimeClientProvider;

    private Provider<BedrockService> bedrockServiceProvider;

    private Provider<BedrockRepositoryImpl> bedrockRepositoryImplProvider;

    private Provider<BedrockRepository> bindBedrockRepositoryProvider;

    private Provider<AppDatabase> provideAppDatabaseProvider;

    private Provider<CalculationDao> provideCalculationDaoProvider;

    private Provider<RecipeFormulaProvider> provideRecipeFormulaProvider;

    private Provider<CalculatorRepositoryImpl> calculatorRepositoryImplProvider;

    private Provider<CalculatorRepository> bindCalculatorRepositoryProvider;

    private Provider<FarmerProfileDao> provideFarmerProfileDaoProvider;

    private Provider<OnboardingRepositoryImpl> onboardingRepositoryImplProvider;

    private Provider<OnboardingRepository> bindOnboardingRepositoryProvider;

    private Provider<TimelineDao> provideTimelineDaoProvider;

    private Provider<TimelineRepositoryImpl> timelineRepositoryImplProvider;

    private Provider<TimelineRepository> bindTimelineRepositoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideSpeechRecognitionServiceProvider = DoubleCheck.provider(new SwitchingProvider<SpeechRecognitionService>(singletonCImpl, 0));
      this.provideTextToSpeechServiceProvider = DoubleCheck.provider(new SwitchingProvider<TextToSpeechService>(singletonCImpl, 1));
      this.provideBedrockRuntimeClientProvider = DoubleCheck.provider(new SwitchingProvider<BedrockRuntimeClient>(singletonCImpl, 4));
      this.bedrockServiceProvider = DoubleCheck.provider(new SwitchingProvider<BedrockService>(singletonCImpl, 3));
      this.bedrockRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 2);
      this.bindBedrockRepositoryProvider = DoubleCheck.provider((Provider) bedrockRepositoryImplProvider);
      this.provideAppDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 7));
      this.provideCalculationDaoProvider = DoubleCheck.provider(new SwitchingProvider<CalculationDao>(singletonCImpl, 6));
      this.provideRecipeFormulaProvider = DoubleCheck.provider(new SwitchingProvider<RecipeFormulaProvider>(singletonCImpl, 8));
      this.calculatorRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 5);
      this.bindCalculatorRepositoryProvider = DoubleCheck.provider((Provider) calculatorRepositoryImplProvider);
      this.provideFarmerProfileDaoProvider = DoubleCheck.provider(new SwitchingProvider<FarmerProfileDao>(singletonCImpl, 10));
      this.onboardingRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 9);
      this.bindOnboardingRepositoryProvider = DoubleCheck.provider((Provider) onboardingRepositoryImplProvider);
      this.provideTimelineDaoProvider = DoubleCheck.provider(new SwitchingProvider<TimelineDao>(singletonCImpl, 12));
      this.timelineRepositoryImplProvider = new SwitchingProvider<>(singletonCImpl, 11);
      this.bindTimelineRepositoryProvider = DoubleCheck.provider((Provider) timelineRepositoryImplProvider);
    }

    @Override
    public void injectPrakritiSahayakApplication(
        PrakritiSahayakApplication prakritiSahayakApplication) {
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
          case 0: // com.prakriti.sahayak.data.remote.speech.SpeechRecognitionService 
          return (T) SpeechModule_ProvideSpeechRecognitionServiceFactory.provideSpeechRecognitionService(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 1: // com.prakriti.sahayak.data.remote.speech.TextToSpeechService 
          return (T) SpeechModule_ProvideTextToSpeechServiceFactory.provideTextToSpeechService(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.prakriti.sahayak.data.repositories.BedrockRepositoryImpl 
          return (T) new BedrockRepositoryImpl(singletonCImpl.bedrockServiceProvider.get());

          case 3: // com.prakriti.sahayak.data.remote.bedrock.BedrockService 
          return (T) new BedrockService(singletonCImpl.provideBedrockRuntimeClientProvider.get());

          case 4: // aws.sdk.kotlin.services.bedrockruntime.BedrockRuntimeClient 
          return (T) NetworkModule_ProvideBedrockRuntimeClientFactory.provideBedrockRuntimeClient();

          case 5: // com.prakriti.sahayak.data.repositories.CalculatorRepositoryImpl 
          return (T) new CalculatorRepositoryImpl(singletonCImpl.provideCalculationDaoProvider.get(), singletonCImpl.provideRecipeFormulaProvider.get(), new CalculationMapper());

          case 6: // com.prakriti.sahayak.data.local.database.CalculationDao 
          return (T) DatabaseModule_ProvideCalculationDaoFactory.provideCalculationDao(singletonCImpl.provideAppDatabaseProvider.get());

          case 7: // com.prakriti.sahayak.data.local.database.AppDatabase 
          return (T) DatabaseModule_ProvideAppDatabaseFactory.provideAppDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 8: // com.prakriti.sahayak.data.local.json.RecipeFormulaProvider 
          return (T) UseCaseModule_ProvideRecipeFormulaProviderFactory.provideRecipeFormulaProvider(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 9: // com.prakriti.sahayak.data.repositories.OnboardingRepositoryImpl 
          return (T) new OnboardingRepositoryImpl(singletonCImpl.provideFarmerProfileDaoProvider.get(), new FarmerProfileMapper());

          case 10: // com.prakriti.sahayak.data.local.database.FarmerProfileDao 
          return (T) DatabaseModule_ProvideFarmerProfileDaoFactory.provideFarmerProfileDao(singletonCImpl.provideAppDatabaseProvider.get());

          case 11: // com.prakriti.sahayak.data.repositories.TimelineRepositoryImpl 
          return (T) new TimelineRepositoryImpl(singletonCImpl.provideTimelineDaoProvider.get(), new TimelineMapper());

          case 12: // com.prakriti.sahayak.data.local.database.TimelineDao 
          return (T) DatabaseModule_ProvideTimelineDaoFactory.provideTimelineDao(singletonCImpl.provideAppDatabaseProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
