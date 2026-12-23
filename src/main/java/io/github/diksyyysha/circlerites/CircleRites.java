package io.github.diksyyysha.circlerites;

import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@Mod(CircleRites.MODID)
public class CircleRites {
    public static final String MODID = "circlerites";
    public static final Logger LOGGER = LogUtils.getLogger();

    //Регистрации
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MODID);

    //Алтарь
    public static final DeferredBlock<Block> RITUAL_ALTAR = BLOCKS.registerSimpleBlock("ritual_altar", BlockBehaviour.Properties.of().mapColor(MapColor.STONE).strength(2.0f));
    public static final DeferredItem<BlockItem> RITUAL_ALTAR_ITEM = ITEMS.registerSimpleBlockItem("ritual_altar", RITUAL_ALTAR);

    //Пьедестал
    public static final DeferredBlock<PedestalBlock> PEDESTAL =
            BLOCKS.registerBlock("pedestal", PedestalBlock::new, BlockBehaviour.Properties.of().strength(2.0f));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PedestalBlockEntity>> PEDESTAL_BE =
            BLOCK_ENTITIES.register("pedestal",
                    () -> BlockEntityType.Builder.of(PedestalBlockEntity::new, PEDESTAL.get()).build(null));
    public static final DeferredItem<BlockItem> PEDESTAL_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("pedestal", PEDESTAL);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN_TAB = CREATIVE_MODE_TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.circlerites"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> RITUAL_ALTAR_ITEM.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(RITUAL_ALTAR.get());
                output.accept(PEDESTAL_BLOCK_ITEM.get());
            }).build());

    public CircleRites(IEventBus modEventBus, ModContainer modContainer) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
    }
}
