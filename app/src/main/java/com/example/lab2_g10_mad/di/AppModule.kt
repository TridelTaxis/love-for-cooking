package com.example.lab2_g10_mad.di

import android.content.Context
import androidx.credentials.CredentialManager
import com.example.lab2_g10_mad.data.auth.AuthRepository
import com.example.lab2_g10_mad.data.auth.SessionManager
import com.example.lab2_g10_mad.data.db.FirestorageDataSource
import com.example.lab2_g10_mad.data.db.FirestoreDataSource
import com.example.lab2_g10_mad.data.db.entity.CookingRoleEntity
import com.example.lab2_g10_mad.data.db.entity.CuisineEntity
import com.example.lab2_g10_mad.data.db.entity.DietaryNeedEntity
import com.example.lab2_g10_mad.data.db.entity.IngredientEntity
import com.example.lab2_g10_mad.data.db.entity.NotificationEntity
import com.example.lab2_g10_mad.data.db.entity.ProfileEntity
import com.example.lab2_g10_mad.data.db.entity.RecipeEntity
import com.example.lab2_g10_mad.data.interfaces.GenericDataSource
import com.example.lab2_g10_mad.data.repository.CookingRoleRepository
import com.example.lab2_g10_mad.data.repository.CuisineRepository
import com.example.lab2_g10_mad.data.repository.DietaryNeedRepository
import com.example.lab2_g10_mad.data.repository.IngredientRepository
import com.example.lab2_g10_mad.data.repository.NotificationRepository
import com.example.lab2_g10_mad.data.repository.ProfileRepository
import com.example.lab2_g10_mad.data.repository.RecipeRepository
import com.example.lab2_g10_mad.data.util.Collections
import com.google.firebase.auth.FirebaseAuth
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Named
import javax.inject.Qualifier
import javax.inject.Singleton

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class RecipesStorage

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class CookingStepsStorage

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class ReviewsStorage

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // Fonti di autenticazione (Auth providers)
    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()

    @Provides
    @Singleton
    fun provideCredentialManager(
        @ApplicationContext context: Context
    ): CredentialManager = CredentialManager.create(context)

    @Provides
    @Singleton
    fun provideAuthRepository(): AuthRepository = SessionManager

    // Fornitore di Firebase Storage (Risolve l'errore di Dagger/MissingBinding)
    @Provides
    @Singleton
    fun provideFirestorageDataSourceProfilePicture(): FirestorageDataSource {
        return FirestorageDataSource(folderName = "profile_pictures")
    }

    @Provides
    @Singleton
    @RecipesStorage
    fun provideRecipesStorage(): FirestorageDataSource {
        return FirestorageDataSource(folderName = "recipes")
    }

    @Provides
    @Singleton
    @CookingStepsStorage
    fun provideCookingStepsStorage(): FirestorageDataSource {
        return FirestorageDataSource(folderName = "cooking_steps")
    }

    @Provides
    @Singleton
    @ReviewsStorage
    fun provideReviewsStorage(): FirestorageDataSource {
        return FirestorageDataSource(folderName = "reviews")
    }

    // Fonti dati di Firestore (Firestore data sources)
    @Provides
    @Singleton
    @Named("notification")
    fun provideNotificationDataSource(): GenericDataSource<NotificationEntity> {
        return FirestoreDataSource(entityName = Collections.NOTIFICATION)
    }

    @Provides
    @Singleton
    @Named("recipe")
    fun provideRecipeDataSource(): GenericDataSource<RecipeEntity> {
        return FirestoreDataSource(entityName = Collections.RECIPE)
    }

    @Provides
    @Singleton
    @Named("profile")
    fun provideProfileDataSource(): GenericDataSource<ProfileEntity> {
        return FirestoreDataSource(entityName = Collections.PROFILE)
    }

    @Provides
    @Singleton
    @Named("cuisine")
    fun provideCuisineDataSource(): GenericDataSource<CuisineEntity> {
        return FirestoreDataSource(entityName = Collections.CUISINE)
    }

    @Provides
    @Singleton
    @Named("ingredient")
    fun provideIngredientDataSource(): GenericDataSource<IngredientEntity> {
        return FirestoreDataSource(entityName = Collections.INGREDIENT)
    }

    @Provides
    @Singleton
    @Named("dietaryNeed")
    fun provideDietaryNeedDataSource(): GenericDataSource<DietaryNeedEntity> {
        return FirestoreDataSource(entityName = Collections.DIETARY_NEED)
    }

    @Provides
    @Singleton
    @Named("cookingRole")
    fun provideCookingRoleDataSource(): GenericDataSource<CookingRoleEntity> {
        return FirestoreDataSource(entityName = Collections.COOKING_ROLE)
    }

    // Repository
    @Provides
    @Singleton
    fun provideRecipeRepository(
        @Named("recipe") dataSource: GenericDataSource<RecipeEntity>,
        @RecipesStorage recipesStorage: FirestorageDataSource,
        @CookingStepsStorage stepsStorage: FirestorageDataSource,
        @ReviewsStorage reviewsStorage: FirestorageDataSource
    ): RecipeRepository {
        return RecipeRepository(dataSource, recipesStorage, stepsStorage, reviewsStorage)
    }

    @Provides
    @Singleton
    fun provideProfileRepository(
        @Named("profile")
        dataSource: GenericDataSource<ProfileEntity>,
        storageSource: FirestorageDataSource
    ): ProfileRepository {
        return ProfileRepository(dataSource, storageSource)
    }

    @Provides
    @Singleton
    fun provideCuisineRepository(
        @Named("cuisine") dataSource: GenericDataSource<CuisineEntity>
    ): CuisineRepository {
        return CuisineRepository(dataSource)
    }

    @Provides
    @Singleton
    fun provideIngredientRepository(
        @Named("ingredient") dataSource: GenericDataSource<IngredientEntity>
    ): IngredientRepository {
        return IngredientRepository(dataSource)
    }

    @Provides
    @Singleton
    fun provideDietaryNeedRepository(
        @Named("dietaryNeed") dataSource: GenericDataSource<DietaryNeedEntity>
    ): DietaryNeedRepository {
        return DietaryNeedRepository(dataSource)
    }

    @Provides
    @Singleton
    fun provideCookingRoleRepository(
        @Named("cookingRole") dataSource: GenericDataSource<CookingRoleEntity>
    ): CookingRoleRepository {
        return CookingRoleRepository(dataSource)
    }

    @Provides
    @Singleton
    fun provideNotificationRepository(
        @Named("notification") dataSource: GenericDataSource<NotificationEntity>
    ): NotificationRepository {
        return NotificationRepository(dataSource)
    }
}