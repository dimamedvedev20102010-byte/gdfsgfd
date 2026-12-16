package com.slayhall.mod.item;

import com.slayhall.mod.SlayHallMod;
import com.slayhall.mod.block.ModBlocks;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import javax.annotation.Nullable;
import java.util.List;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SlayHallMod.MOD_ID);

    public static final RegistryObject<Item> HALL_BLACK_PANEL = reg("hall_black_panel", ModBlocks.HALL_BLACK_PANEL, null);
    public static final RegistryObject<Item> HALL_BLACK_FLOOR = reg("hall_black_floor", ModBlocks.HALL_BLACK_FLOOR, null);
    public static final RegistryObject<Item> ORANGE_RUNWAY_BLOCK = reg("orange_runway_block", ModBlocks.ORANGE_RUNWAY_BLOCK, "Яркий оранжевый подиум к сцене");
    public static final RegistryObject<Item> STAGE_EDGE_LED = reg("stage_edge_led", ModBlocks.STAGE_EDGE_LED, "Блок сцены с оранжевой LED-полосой");
    public static final RegistryObject<Item> STAGE_STEP_LED = reg("stage_step_led", ModBlocks.STAGE_STEP_LED, "Ступеньки на сцену с LED-подсветкой");
    public static final RegistryObject<Item> STAGE_TRUSS = reg("stage_truss", ModBlocks.STAGE_TRUSS, "Ферма для подвеса света под потолком");
    public static final RegistryObject<Item> LED_BAR_LIGHT = reg("led_bar_light", ModBlocks.LED_BAR_LIGHT, "Двойная светодиодная балка над сценой");
    public static final RegistryObject<Item> CEILING_SPOTLIGHT = reg("ceiling_spotlight", ModBlocks.CEILING_SPOTLIGHT, "Пускает лучи вниз! ПКМ — сменить цвет (белый/оранжевый/красный)");
    public static final RegistryObject<Item> GOTHIC_LED_PANEL = reg("gothic_led_panel", ModBlocks.GOTHIC_LED_PANEL, "Светящаяся панель для боковых готических арок");
    public static final RegistryObject<Item> GOTHIC_ARCH_PILLAR = reg("gothic_arch_pillar", ModBlocks.GOTHIC_ARCH_PILLAR, "Колонна для обрамления готических арок");
    public static final RegistryObject<Item> SCREEN_SLAY_PANEL = reg("screen_slay_panel", ModBlocks.SCREEN_SLAY_PANEL, "Большой сценический экран 3x3 с логотипом SLAY");
    public static final RegistryObject<Item> SCREEN_FRAME_GOLD = reg("screen_frame_gold", ModBlocks.SCREEN_FRAME_GOLD, "Рамка для экранов номинантов");
    public static final RegistryObject<Item> CRYSTAL_HEART_CENTERPIECE = reg("crystal_heart_centerpiece", ModBlocks.CRYSTAL_HEART_CENTERPIECE, "Центральная 3D-фигура сцены: кристальное сердце в звезде");
    public static final RegistryObject<Item> SPIKY_GOLD_CHAIN = reg("spiky_gold_chain", ModBlocks.SPIKY_GOLD_CHAIN, "Шипастые цепи/лозы для задника сцены");
    public static final RegistryObject<Item> BANQUET_TABLE = reg("banquet_table", ModBlocks.BANQUET_TABLE, "Ставьте 2x2 для больших банкетных столов");
    public static final RegistryObject<Item> BANQUET_CHAIR = reg("banquet_chair", ModBlocks.BANQUET_CHAIR, "ПКМ по стулу — сесть!");
    public static final RegistryObject<Item> BANQUET_DISHES = reg("banquet_dishes", ModBlocks.BANQUET_DISHES, "Ставится сверху на банкетный стол");
    public static final RegistryObject<Item> TABLE_NUMBER_STAND = reg("table_number_stand", ModBlocks.TABLE_NUMBER_STAND, "Табличка с номером банкетного стола");

    private static RegistryObject<Item> reg(String name, RegistryObject<Block> block, @Nullable String hint) {
        return ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().rarity(name.equals("crystal_heart_centerpiece") ? Rarity.EPIC : Rarity.COMMON)) {
            @Override
            public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
                if (hint != null) {
                    tooltip.add(Component.literal(hint).withStyle(ChatFormatting.GOLD));
                }
                super.appendHoverText(stack, level, tooltip, flag);
            }
        });
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
