// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.tiles;

import forestry.api.multiblock.IMultiblockLogicFarm;
import forestry.farming.gui.ContainerFarm;
import net.minecraft.inventory.Container;
import forestry.farming.gui.GuiFarm;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.owner.IOwnerHandler;
import forestry.api.core.IErrorLogic;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import forestry.api.circuits.ICircuitSocketType;
import net.minecraft.item.ItemStack;
import forestry.farming.blocks.EnumFarmBlockType;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.inventory.IInventoryAdapter;
import forestry.api.multiblock.IMultiblockController;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.farming.models.EnumFarmBlockTexture;
import forestry.core.tiles.ITitled;
import forestry.core.owner.IOwnedTile;
import forestry.api.core.IErrorLogicSource;
import forestry.core.network.IStreamableGui;
import forestry.core.circuits.ISocketable;
import forestry.api.multiblock.IFarmComponent;
import forestry.farming.multiblock.MultiblockLogicFarm;
import forestry.core.multiblock.MultiblockTileEntityForestry;

public abstract class TileFarm extends MultiblockTileEntityForestry<MultiblockLogicFarm> implements IFarmComponent, ISocketable, IStreamableGui, IErrorLogicSource, IOwnedTile, ITitled
{
    private EnumFarmBlockTexture farmBlockTexture;
    
    protected TileFarm() {
        super(new MultiblockLogicFarm());
        this.farmBlockTexture = EnumFarmBlockTexture.BRICK_STONE;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    @Override
    public void onMachineAssembled(final IMultiblockController multiblockController, final BlockPos minCoord, final BlockPos maxCoord) {
        this.field_145850_b.func_175685_c(this.func_174877_v(), this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c(), false);
        this.func_70296_d();
    }
    
    @Override
    public void onMachineBroken() {
        this.field_145850_b.func_175685_c(this.func_174877_v(), this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c(), false);
        this.func_70296_d();
    }
    
    @Override
    public IInventoryAdapter getInternalInventory() {
        return this.getMultiblockLogic().getController().getInternalInventory();
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.farmBlockTexture = EnumFarmBlockTexture.getFromCompound(nbttagcompound);
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.farmBlockTexture.saveToCompound(nbttagcompound);
        return nbttagcompound;
    }
    
    public void setFarmBlockTexture(final EnumFarmBlockTexture farmBlockTexture) {
        if (this.farmBlockTexture != farmBlockTexture) {
            this.farmBlockTexture = farmBlockTexture;
            this.field_145850_b.func_175704_b(this.func_174877_v(), this.func_174877_v());
        }
    }
    
    public EnumFarmBlockTexture getFarmBlockTexture() {
        return this.farmBlockTexture;
    }
    
    public EnumFarmBlockType getFarmBlockType() {
        return EnumFarmBlockType.VALUES[this.func_145832_p()];
    }
    
    @Override
    protected void encodeDescriptionPacket(final NBTTagCompound packetData) {
        super.encodeDescriptionPacket(packetData);
        this.farmBlockTexture.saveToCompound(packetData);
    }
    
    @Override
    protected void decodeDescriptionPacket(final NBTTagCompound packetData) {
        super.decodeDescriptionPacket(packetData);
        final EnumFarmBlockTexture farmBlockTexture = EnumFarmBlockTexture.getFromCompound(packetData);
        this.setFarmBlockTexture(farmBlockTexture);
    }
    
    @Override
    public int getSocketCount() {
        return this.getMultiblockLogic().getController().getSocketCount();
    }
    
    @Override
    public ItemStack getSocket(final int slot) {
        return this.getMultiblockLogic().getController().getSocket(slot);
    }
    
    @Override
    public void setSocket(final int slot, final ItemStack stack) {
        this.getMultiblockLogic().getController().setSocket(slot, stack);
    }
    
    @Override
    public ICircuitSocketType getSocketType() {
        return this.getMultiblockLogic().getController().getSocketType();
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        this.getMultiblockLogic().getController().writeGuiData(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        this.getMultiblockLogic().getController().readGuiData(data);
    }
    
    @Override
    public IErrorLogic getErrorLogic() {
        return this.getMultiblockLogic().getController().getErrorLogic();
    }
    
    @Override
    public IOwnerHandler getOwnerHandler() {
        return this.getMultiblockLogic().getController().getOwnerHandler();
    }
    
    @Override
    public String getUnlocalizedTitle() {
        return "for.gui.farm.title";
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiFarm(player, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerFarm(player.field_71071_by, this);
    }
}
