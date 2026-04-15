// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import net.minecraft.inventory.Container;
import forestry.core.gui.GuiNaturalistInventory;
import forestry.core.gui.ContainerNaturalistInventory;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import forestry.core.gui.IGuiHandlerTile;
import forestry.core.gui.GuiHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.init.SoundEvents;
import forestry.core.inventory.IInventoryAdapter;
import forestry.core.inventory.InventoryNaturalistChest;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.util.math.AxisAlignedBB;
import forestry.core.gui.IPagedInventory;

public abstract class TileNaturalistChest extends TileBase implements IPagedInventory
{
    private static final float lidAngleVariationPerTick = 0.1f;
    public static final AxisAlignedBB chestBoundingBox;
    private final ISpeciesRoot speciesRoot;
    public float lidAngle;
    public float prevLidAngle;
    private int numPlayersUsing;
    
    public TileNaturalistChest(final ISpeciesRoot speciesRoot) {
        this.speciesRoot = speciesRoot;
        this.setInternalInventory(new InventoryNaturalistChest(this, speciesRoot));
    }
    
    public void increaseNumPlayersUsing() {
        ++this.numPlayersUsing;
        this.setNeedsNetworkUpdate();
    }
    
    public void decreaseNumPlayersUsing() {
        --this.numPlayersUsing;
        if (this.numPlayersUsing < 0) {
            this.numPlayersUsing = 0;
        }
        this.setNeedsNetworkUpdate();
    }
    
    @Override
    protected void updateClientSide() {
        this.updates();
    }
    
    @Override
    protected void updateServerSide() {
        this.updates();
    }
    
    private void updates() {
        this.prevLidAngle = this.lidAngle;
        if (this.numPlayersUsing > 0 && this.lidAngle == 0.0f) {
            this.playLidSound(SoundEvents.field_187657_V);
        }
        if ((this.numPlayersUsing == 0 && this.lidAngle > 0.0f) || (this.numPlayersUsing > 0 && this.lidAngle < 1.0f)) {
            final float oldAngle = this.lidAngle;
            if (this.numPlayersUsing > 0) {
                this.lidAngle += 0.1f;
            }
            else {
                this.lidAngle -= 0.1f;
            }
            this.lidAngle = Math.max(Math.min(this.lidAngle, 1.0f), 0.0f);
            if (this.lidAngle < 0.5f && oldAngle >= 0.5f) {
                this.playLidSound(SoundEvents.field_187651_T);
            }
        }
    }
    
    private void playLidSound(final SoundEvent sound) {
        this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), sound, SoundCategory.BLOCKS, 0.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.1f + 0.9f);
    }
    
    @Override
    public void flipPage(final EntityPlayer player, final short page) {
        GuiHandler.openGui(player, this, page);
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        data.writeInt(this.numPlayersUsing);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.numPlayersUsing = data.readInt();
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int page) {
        final ContainerNaturalistInventory container = new ContainerNaturalistInventory(player.field_71071_by, this, page);
        return new GuiNaturalistInventory(this.speciesRoot, player, container, page, 5);
    }
    
    public Container getContainer(final EntityPlayer player, final int page) {
        return new ContainerNaturalistInventory(player.field_71071_by, this, page);
    }
    
    static {
        chestBoundingBox = new AxisAlignedBB(0.0625, 0.0, 0.0625, 0.9375, 0.875, 0.9375);
    }
}
