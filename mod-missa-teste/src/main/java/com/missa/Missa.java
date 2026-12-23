package com.missa;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod("missabloco")
public class Missa {
    static final DeferredRegister.Blocks BLOCOS = DeferredRegister.createBlocks("missabloco");
    static final DeferredRegister.Items ITENS = DeferredRegister.createItems("missabloco");
    static final DeferredRegister<CreativeModeTab> ABAS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "missabloco");

    static final DeferredBlock<Forma> CALICE = BLOCOS.registerBlock("calice",
        p -> new Forma(p, Block.box(5, 0, 5, 11, 8, 11)), BlockBehaviour.Properties.of().strength(0.5f).noOcclusion());
    static final DeferredBlock<Forma> SACRARIO = BLOCOS.registerBlock("sacrario",
        p -> new Forma(p, Block.box(0, 0, 0, 16, 16, 16)), BlockBehaviour.Properties.of().strength(1.5f).noOcclusion());

    static final DeferredItem<BlockItem> CALICE_ITEM = ITENS.registerSimpleBlockItem(CALICE);
    static final DeferredItem<BlockItem> SACRARIO_ITEM = ITENS.registerSimpleBlockItem(SACRARIO);

    public Missa(IEventBus bus) {
        ABAS.register("missa", () -> CreativeModeTab.builder()
            .title(Component.literal("Missa"))
            .icon(() -> new ItemStack(CALICE_ITEM.get()))
            .displayItems((params, saida) -> {
                saida.accept(CALICE_ITEM.get());
                saida.accept(SACRARIO_ITEM.get());
            })
            .build());
        BLOCOS.register(bus);
        ITENS.register(bus);
        ABAS.register(bus);
    }
}
