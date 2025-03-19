package in2000.prosjektoppgave.team_22.dependency_injection

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRepoClass(): RepoClass {
        return RepoClass()
    }
    @Provides
    @Singleton
    fun provideAnotherRepo(): AnotherRepo {
        return AnotherRepo()
    }
}