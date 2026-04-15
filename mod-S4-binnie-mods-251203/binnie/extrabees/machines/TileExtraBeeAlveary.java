// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines;

import forestry.api.apiculture.DefaultBeeListener;
import forestry.api.apiculture.DefaultBeeModifier;
import forestry.api.multiblock.IMultiblockLogic;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.machines.IMachine;
import forestry.api.multiblock.IMultiblockController;
import forestry.api.multiblock.IMultiblockComponent;
import java.util.Collection;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.math.BlockPos;
import binnie.core.machines.MachinePackage;
import forestry.api.multiblock.MultiblockManager;
import forestry.api.multiblock.IMultiblockLogicAlveary;
import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import forestry.api.multiblock.IAlvearyComponent;
import binnie.core.machines.TileEntityMachine;

public class TileExtraBeeAlveary extends TileEntityMachine implements IAlvearyComponent.Active, IAlvearyComponent.BeeModifier, IAlvearyComponent.BeeListener
{
    private static final IBeeModifier BLANK_MODIFIER;
    private static final IBeeListener BLANK_LISTENER;
    private IMultiblockLogicAlveary structureLogic;
    
    public TileExtraBeeAlveary() {
        this.structureLogic = MultiblockManager.logicFactory.createAlvearyLogic();
    }
    
    public TileExtraBeeAlveary(final ExtraBeeMachines.AlvearyPackage alvearyPackage) {
        super(alvearyPackage);
        this.structureLogic = MultiblockManager.logicFactory.createAlvearyLogic();
    }
    
    public BlockPos getCoordinates() {
        return this.func_174877_v();
    }
    
    public GameProfile getOwner() {
        return this.getMachine().getOwner();
    }
    
    public Collection<IMultiblockComponent> getAlvearyBlocks() {
        return this.structureLogic.getController().getComponents();
    }
    
    public void onMachineAssembled(final IMultiblockController multiblockController, final BlockPos minCoord, final BlockPos maxCoord) {
    }
    
    public void onMachineBroken() {
    }
    
    public IMultiblockLogicAlveary getMultiblockLogic() {
        return this.structureLogic;
    }
    
    public void updateClient(final int arg0) {
        super.func_73660_a();
    }
    
    public void updateServer(final int arg0) {
        super.func_73660_a();
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        this.structureLogic.invalidate(this.field_145850_b, (IMultiblockComponent)this);
    }
    
    @Override
    public void onChunkUnload() {
        super.onChunkUnload();
        this.structureLogic.onChunkUnload(this.field_145850_b, (IMultiblockComponent)this);
    }
    
    public void func_145829_t() {
        this.structureLogic.validate(this.field_145850_b, (IMultiblockComponent)this);
    }
    
    public IBeeModifier getBeeModifier() {
        final IMachine machine = this.getMachine();
        if (machine == null) {
            return TileExtraBeeAlveary.BLANK_MODIFIER;
        }
        final IBeeModifier modifier = machine.getInterface(IBeeModifier.class);
        if (modifier != null) {
            return modifier;
        }
        return TileExtraBeeAlveary.BLANK_MODIFIER;
    }
    
    public IBeeListener getBeeListener() {
        final IMachine machine = this.getMachine();
        if (machine == null) {
            return TileExtraBeeAlveary.BLANK_LISTENER;
        }
        final IBeeListener listener = machine.getInterface(IBeeListener.class);
        if (listener != null) {
            return listener;
        }
        return TileExtraBeeAlveary.BLANK_LISTENER;
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTagCompound2) {
        final NBTTagCompound nbtTagCompound3 = super.func_189515_b(nbtTagCompound2);
        final NBTTagCompound tag = new NBTTagCompound();
        this.structureLogic.writeToNBT(tag);
        nbtTagCompound3.func_74782_a("structureLogic", (NBTBase)tag);
        return nbtTagCompound3;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTagCompound) {
        super.func_145839_a(nbtTagCompound);
        final NBTTagCompound tag = nbtTagCompound.func_74775_l("structureLogic");
        if (!tag.func_82582_d()) {
            this.structureLogic.readFromNBT(tag);
        }
    }
    
    static {
        BLANK_MODIFIER = (IBeeModifier)new DefaultBeeModifier();
        BLANK_LISTENER = (IBeeListener)new DefaultBeeListener();
    }
}
