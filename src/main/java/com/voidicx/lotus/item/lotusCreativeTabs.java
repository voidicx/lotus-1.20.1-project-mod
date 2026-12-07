package com.voidicx.lotus.item;

import com.voidicx.lotus.lotus;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class lotusCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, lotus.MODID);

    public static  final RegistryObject<CreativeModeTab> LOTUS_TAB = CREATIVE_MODE_TABS.register("lotus_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(itemsCon.BEGONE.get()))
                    .title(Component.translatable("creativetab.lotus_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(itemsCon.BEGONE.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}

