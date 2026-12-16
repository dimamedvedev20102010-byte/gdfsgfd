package com.slayhall.mod.item;

import com.slayhall.mod.SlayHallMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SlayHallMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TAB = CREATIVE_MODE_TABS.register("slayhall_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.CRYSTAL_HEART_CENTERPIECE.get()))
                    .title(Component.translatable("creativetab.slayhall_tab"))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.HALL_BLACK_PANEL.get());
                        output.accept(ModItems.HALL_BLACK_FLOOR.get());
                        output.accept(ModItems.ORANGE_RUNWAY_BLOCK.get());
                        output.accept(ModItems.STAGE_EDGE_LED.get());
                        output.accept(ModItems.STAGE_STEP_LED.get());
                        output.accept(ModItems.STAGE_TRUSS.get());
                        output.accept(ModItems.LED_BAR_LIGHT.get());
                        output.accept(ModItems.CEILING_SPOTLIGHT.get());
                        output.accept(ModItems.GOTHIC_LED_PANEL.get());
                        output.accept(ModItems.GOTHIC_ARCH_PILLAR.get());
                        output.accept(ModItems.SCREEN_SLAY_PANEL.get());
                        output.accept(ModItems.SCREEN_FRAME_GOLD.get());
                        output.accept(ModItems.CRYSTAL_HEART_CENTERPIECE.get());
                        output.accept(ModItems.SPIKY_GOLD_CHAIN.get());
                        output.accept(ModItems.BANQUET_TABLE.get());
                        output.accept(ModItems.BANQUET_CHAIR.get());
                        output.accept(ModItems.BANQUET_DISHES.get());
                        output.accept(ModItems.TABLE_NUMBER_STAND.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
