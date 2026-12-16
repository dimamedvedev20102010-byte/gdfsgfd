package com.slayhall.mod.block;

import com.slayhall.mod.SlayHallMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, SlayHallMod.MOD_ID);

    // Архитектура зала и сцены
    public static final RegistryObject<Block> HALL_BLACK_PANEL = BLOCKS.register("hall_black_panel",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.0F, 6.0F).sound(SoundType.STONE)));

    public static final RegistryObject<Block> HALL_BLACK_FLOOR = BLOCKS.register("hall_black_floor",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.0F, 6.0F).sound(SoundType.STONE)));

    public static final RegistryObject<Block> ORANGE_RUNWAY_BLOCK = BLOCKS.register("orange_runway_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.0F, 3.0F).sound(SoundType.WOOL).lightLevel(s -> 4)));

    public static final RegistryObject<Block> STAGE_EDGE_LED = BLOCKS.register("stage_edge_led",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.0F, 6.0F).sound(SoundType.STONE).lightLevel(s -> 12)));

    public static final RegistryObject<Block> STAGE_STEP_LED = BLOCKS.register("stage_step_led",
            () -> new StairBlock(() -> STAGE_EDGE_LED.get().defaultBlockState(),
                    BlockBehaviour.Properties.of().strength(2.0F, 6.0F).sound(SoundType.STONE).lightLevel(s -> 12)));

    // Свет и фермы под потолком
    public static final RegistryObject<Block> STAGE_TRUSS = BLOCKS.register("stage_truss",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5F, 6.0F).sound(SoundType.METAL).noOcclusion()));

    public static final RegistryObject<Block> LED_BAR_LIGHT = BLOCKS.register("led_bar_light",
            () -> new HorizontalDecorBlock(BlockBehaviour.Properties.of()
                    .strength(1.0F).sound(SoundType.GLASS).noOcclusion().lightLevel(s -> 15),
                    Block.box(1, 4, 6, 15, 12, 10), false));

    public static final RegistryObject<Block> CEILING_SPOTLIGHT = BLOCKS.register("ceiling_spotlight",
            () -> new CeilingSpotlightBlock(BlockBehaviour.Properties.of()
                    .strength(1.5F).sound(SoundType.METAL).noOcclusion().lightLevel(s -> 15)));

    // Готические арки, экраны и центр сцены
    public static final RegistryObject<Block> GOTHIC_LED_PANEL = BLOCKS.register("gothic_led_panel",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.GLASS).lightLevel(s -> 13)));

    public static final RegistryObject<Block> GOTHIC_ARCH_PILLAR = BLOCKS.register("gothic_arch_pillar",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.5F).sound(SoundType.STONE).lightLevel(s -> 8)));

    public static final RegistryObject<Block> SCREEN_SLAY_PANEL = BLOCKS.register("screen_slay_panel",
            () -> new HorizontalDecorBlock(BlockBehaviour.Properties.of()
                    .strength(2.0F).sound(SoundType.GLASS).noOcclusion().lightLevel(s -> 12),
                    Block.box(0, 0, 12, 16, 16, 16), false));

    public static final RegistryObject<Block> SCREEN_FRAME_GOLD = BLOCKS.register("screen_frame_gold",
            () -> new Block(BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.METAL).lightLevel(s -> 9)));

    public static final RegistryObject<Block> CRYSTAL_HEART_CENTERPIECE = BLOCKS.register("crystal_heart_centerpiece",
            () -> new HorizontalDecorBlock(BlockBehaviour.Properties.of()
                    .strength(3.0F).sound(SoundType.AMETHYST).noOcclusion().lightLevel(s -> 14),
                    Block.box(2, 0, 2, 14, 16, 14), true));

    public static final RegistryObject<Block> SPIKY_GOLD_CHAIN = BLOCKS.register("spiky_gold_chain",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.5F).sound(SoundType.CHAIN).noCollission().noOcclusion().lightLevel(s -> 9)));

    // Банкетная зона для гостей
    public static final RegistryObject<Block> BANQUET_TABLE = BLOCKS.register("banquet_table",
            () -> new Block(BlockBehaviour.Properties.of().strength(1.5F).sound(SoundType.WOOL)));

    public static final RegistryObject<Block> BANQUET_CHAIR = BLOCKS.register("banquet_chair",
            () -> new BanquetChairBlock(BlockBehaviour.Properties.of().strength(1.5F).sound(SoundType.METAL).noOcclusion()));

    public static final RegistryObject<Block> BANQUET_DISHES = BLOCKS.register("banquet_dishes",
            () -> new HorizontalDecorBlock(BlockBehaviour.Properties.of()
                    .strength(0.4F).sound(SoundType.GLASS).noOcclusion(),
                    Block.box(2, 0, 2, 14, 4, 14), false));

    public static final RegistryObject<Block> TABLE_NUMBER_STAND = BLOCKS.register("table_number_stand",
            () -> new HorizontalDecorBlock(BlockBehaviour.Properties.of()
                    .strength(0.4F).sound(SoundType.WOOD).noOcclusion(),
                    Block.box(5, 0, 6, 11, 8.5, 10), false));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
