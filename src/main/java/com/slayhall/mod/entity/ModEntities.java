package com.slayhall.mod.entity;

import com.slayhall.mod.SlayHallMod;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, SlayHallMod.MOD_ID);

    public static final RegistryObject<EntityType<HallSeatEntity>> SEAT =
            ENTITY_TYPES.register("seat",
                    () -> EntityType.Builder.<HallSeatEntity>of(HallSeatEntity::new, MobCategory.MISC)
                            .sized(0.01F, 0.01F)
                            .noSummon()
                            .clientTrackingRange(4)
                            .build("seat"));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
