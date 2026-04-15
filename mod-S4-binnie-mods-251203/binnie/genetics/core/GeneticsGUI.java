// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.core;

import binnie.genetics.gui.punnett.WindowPunnettSquare;
import binnie.genetics.gui.analyst.WindowAnalyst;
import binnie.genetics.machine.splicer.WindowSplicer;
import binnie.genetics.machine.acclimatiser.WindowAcclimatiser;
import binnie.genetics.machine.craftgui.WindowGeneBankMaster;
import binnie.genetics.machine.incubator.WindowIncubator;
import binnie.genetics.machine.analyser.WindowAnalyser;
import binnie.genetics.machine.craftgui.WindowGeneBank;
import binnie.genetics.machine.inoculator.WindowInoculator;
import binnie.genetics.machine.polymeriser.WindowPolymeriser;
import binnie.genetics.machine.sequencer.WindowSequencer;
import binnie.genetics.machine.isolator.WindowIsolator;
import binnie.genetics.machine.genepool.WindowGenepool;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import binnie.core.gui.minecraft.Window;
import net.minecraftforge.fml.relauncher.Side;
import javax.annotation.Nullable;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.IBinnieGUID;

public enum GeneticsGUI implements IBinnieGUID
{
    GENEPOOL(WindowGenepool::new), 
    ISOLATOR(WindowIsolator::new), 
    SEQUENCER(WindowSequencer::new), 
    POLYMERISER(WindowPolymeriser::new), 
    INOCULATOR(WindowInoculator::new), 
    GENE_BANK(WindowGeneBank::new), 
    ANALYSER(WindowAnalyser::new), 
    INCUBATOR(WindowIncubator::new), 
    DATABASE(WindowGeneBank::new), 
    DATABASE_MASTER(WindowGeneBankMaster::new), 
    ACCLIMATISER(WindowAcclimatiser::new), 
    SPLICER(WindowSplicer::new), 
    ANALYST(WindowAnalyst.create(false, false)), 
    REGISTRY(WindowAnalyst.create(true, false)), 
    MASTER_REGISTRY(WindowAnalyst.create(true, true)), 
    PUNNETT_SQUARE(WindowPunnettSquare::create);
    
    private final WindowFactory windowFactory;
    
    private GeneticsGUI(final WindowFactory windowFactory) {
        this.windowFactory = windowFactory;
    }
    
    public Window getWindow(final EntityPlayer player, @Nullable final IInventory object, final Side side) {
        return this.windowFactory.create(player, object, side);
    }
    
    @Override
    public Window getWindow(final EntityPlayer player, final World world, final int x, final int y, final int z, final Side side) {
        final TileEntity tileEntity = world.func_175625_s(new BlockPos(x, y, z));
        IInventory object = null;
        if (tileEntity instanceof IInventory) {
            object = (IInventory)tileEntity;
        }
        return this.getWindow(player, object, side);
    }
    
    public interface WindowFactory
    {
        Window create(final EntityPlayer p0, @Nullable final IInventory p1, final Side p2);
    }
}
