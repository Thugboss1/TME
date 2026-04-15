// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.inventory;

import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import io.github.phantamanta44.libnine.InitMe;
import io.github.phantamanta44.libnine.LibNine;
import io.github.phantamanta44.threng.client.gui.GuiEnergizer;
import io.github.phantamanta44.threng.client.gui.GuiBigAssembler;
import io.github.phantamanta44.threng.client.gui.GuiLevelMaintainer;
import io.github.phantamanta44.threng.client.gui.GuiFastCraftingBus;
import io.github.phantamanta44.threng.client.gui.GuiEtcher;
import io.github.phantamanta44.threng.client.gui.GuiCentrifuge;
import io.github.phantamanta44.threng.client.gui.GuiAggregator;
import io.github.phantamanta44.libnine.gui.GuiIdentity;

public class ThrEngGuis
{
    public static final GuiIdentity<ContainerAggregator, GuiAggregator> AGGREGATOR;
    public static final GuiIdentity<ContainerCentrifuge, GuiCentrifuge> CENTRIFUGE;
    public static final GuiIdentity<ContainerEtcher, GuiEtcher> ETCHER;
    public static final GuiIdentity<ContainerFastCraftingBus, GuiFastCraftingBus> FAST_CRAFTER;
    public static final GuiIdentity<ContainerLevelMaintainer, GuiLevelMaintainer> LEVEL_MAINTAINER;
    public static final GuiIdentity<ContainerBigAssembler, GuiBigAssembler> BIG_ASSEMBLER;
    public static final GuiIdentity<ContainerEnergizer, GuiEnergizer> ENERGIZER;
    
    @InitMe("threng")
    public static void registerCommon() {
        LibNine.PROXY.getRegistrar().queueGuiServerReg((GuiIdentity)ThrEngGuis.AGGREGATOR, ContainerAggregator::new);
        LibNine.PROXY.getRegistrar().queueGuiServerReg((GuiIdentity)ThrEngGuis.CENTRIFUGE, ContainerCentrifuge::new);
        LibNine.PROXY.getRegistrar().queueGuiServerReg((GuiIdentity)ThrEngGuis.ETCHER, ContainerEtcher::new);
        LibNine.PROXY.getRegistrar().queueGuiServerReg((GuiIdentity)ThrEngGuis.FAST_CRAFTER, ContainerFastCraftingBus::new);
        LibNine.PROXY.getRegistrar().queueGuiServerReg((GuiIdentity)ThrEngGuis.LEVEL_MAINTAINER, ContainerLevelMaintainer::new);
        LibNine.PROXY.getRegistrar().queueGuiServerReg((GuiIdentity)ThrEngGuis.BIG_ASSEMBLER, ContainerBigAssembler::new);
        LibNine.PROXY.getRegistrar().queueGuiServerReg((GuiIdentity)ThrEngGuis.ENERGIZER, ContainerEnergizer::new);
    }
    
    @SideOnly(Side.CLIENT)
    @InitMe(value = "threng", sides = { Side.CLIENT })
    public static void registerClient() {
        LibNine.PROXY.getRegistrar().queueGuiClientReg((GuiIdentity)ThrEngGuis.AGGREGATOR, (c, w, p, x, y, z) -> new GuiAggregator(c));
        LibNine.PROXY.getRegistrar().queueGuiClientReg((GuiIdentity)ThrEngGuis.CENTRIFUGE, (c, w, p, x, y, z) -> new GuiCentrifuge(c));
        LibNine.PROXY.getRegistrar().queueGuiClientReg((GuiIdentity)ThrEngGuis.ETCHER, (c, w, p, x, y, z) -> new GuiEtcher(c));
        LibNine.PROXY.getRegistrar().queueGuiClientReg((GuiIdentity)ThrEngGuis.FAST_CRAFTER, (c, w, p, x, y, z) -> new GuiFastCraftingBus(c));
        LibNine.PROXY.getRegistrar().queueGuiClientReg((GuiIdentity)ThrEngGuis.LEVEL_MAINTAINER, (c, w, p, x, y, z) -> new GuiLevelMaintainer(c));
        LibNine.PROXY.getRegistrar().queueGuiClientReg((GuiIdentity)ThrEngGuis.BIG_ASSEMBLER, (c, w, p, x, y, z) -> new GuiBigAssembler(c));
        LibNine.PROXY.getRegistrar().queueGuiClientReg((GuiIdentity)ThrEngGuis.ENERGIZER, (c, w, p, x, y, z) -> new GuiEnergizer(c));
    }
    
    static {
        AGGREGATOR = new GuiIdentity("aggregator", (Class)ContainerAggregator.class);
        CENTRIFUGE = new GuiIdentity("centrifuge", (Class)ContainerCentrifuge.class);
        ETCHER = new GuiIdentity("etcher", (Class)ContainerEtcher.class);
        FAST_CRAFTER = new GuiIdentity("fast_crafter", (Class)ContainerFastCraftingBus.class);
        LEVEL_MAINTAINER = new GuiIdentity("level_maintainer", (Class)ContainerLevelMaintainer.class);
        BIG_ASSEMBLER = new GuiIdentity("big_assembler", (Class)ContainerBigAssembler.class);
        ENERGIZER = new GuiIdentity("energizer", (Class)ContainerEnergizer.class);
    }
}
