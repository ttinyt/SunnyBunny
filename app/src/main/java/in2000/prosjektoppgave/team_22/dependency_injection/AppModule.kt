package in2000.prosjektoppgave.team_22.dependency_injection

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import in2000.prosjektoppgave.team_22.data.room.AddressRepository
import in2000.prosjektoppgave.team_22.data.MasterRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    /* Nedenfor er det vist hvordan vi kan legge inn dependencies.
    * Det er bare å erstatte koden med funksjonell kode :)
    * */

    @Provides
    @Singleton
    fun provideRoomRepository() : AddressRepository {
        return AddressRepository()
    }

    @Provides
    @Singleton
    fun provideMasterRepository(): MasterRepository{
        return MasterRepository()
    }

//    @Provides
//    @Singleton
//    fun provideRepoClass(): RepoClass {
//        return RepoClass()
//    }
//    @Provides
//    @Singleton
//    fun provideAnotherRepo(): AnotherRepo {
//        return AnotherRepo()
//    }
}