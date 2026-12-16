package com.slayhall.mod;

import com.slayhall.mod.block.ModBlocks;
import com.slayhall.mod.entity.ModEntities;
import com.slayhall.mod.item.ModCreativeTabs;
import com.slayhall.mod.item.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(SlayHallMod.MOD_ID)
public class SlayHallMod {
    public static final String MOD_ID = "slayhall";

    public SlayHallMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModEntities.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }
}
