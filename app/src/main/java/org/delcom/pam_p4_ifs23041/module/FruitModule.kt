package org.delcom.pam_p4_ifs23041.module

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import org.delcom.pam_p4_ifs23041.network.fruits.service.IFruitAppContainer
import org.delcom.pam_p4_ifs23041.network.fruits.service.IFruitRepository
import org.delcom.pam_p4_ifs23041.network.fruits.service.FruitAppContainer


@Module
@InstallIn(SingletonComponent::class)
object FruitModule {
    @Provides
    fun provideFruitContainer(): IFruitAppContainer {
        return FruitAppContainer()
    }

    @Provides
    fun provideFruitRepository(container: IFruitAppContainer): IFruitRepository {
        return container.fruitRepository
    }
}