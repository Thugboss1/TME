// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import net.minecraft.tileentity.TileEntity;
import noppes.npcs.api.ITimers;
import noppes.npcs.api.block.ITextPlane;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.api.NpcAPI;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.item.IItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import noppes.npcs.blocks.tiles.TileScripted;
import noppes.npcs.api.block.IBlockScripted;

public class BlockScriptedWrapper extends BlockWrapper implements IBlockScripted
{
    private TileScripted tile;
    
    public BlockScriptedWrapper(final World world, final Block block, final BlockPos pos) {
        super(world, block, pos);
        this.tile = (TileScripted)super.tile;
    }
    
    @Override
    public void setModel(final IItemStack item) {
        if (item == null) {
            this.tile.setItemModel(null, null);
        }
        else {
            this.tile.setItemModel(item.getMCItemStack(), Block.func_149634_a(item.getMCItemStack().func_77973_b()));
        }
    }
    
    @Override
    public void setModel(final String name) {
        if (name == null) {
            this.tile.setItemModel(null, null);
        }
        else {
            final ResourceLocation loc = new ResourceLocation(name);
            final Block block = (Block)Block.field_149771_c.func_82594_a((Object)loc);
            this.tile.setItemModel(new ItemStack((Item)Item.field_150901_e.func_82594_a((Object)loc)), block);
        }
    }
    
    @Override
    public IItemStack getModel() {
        return NpcAPI.Instance().getIItemStack(this.tile.itemModel);
    }
    
    @Override
    public void setRedstonePower(final int strength) {
        this.tile.setRedstonePower(strength);
    }
    
    @Override
    public int getRedstonePower() {
        return this.tile.powering;
    }
    
    @Override
    public void setIsLadder(final boolean bo) {
        this.tile.isLadder = bo;
        this.tile.needsClientUpdate = true;
    }
    
    @Override
    public boolean getIsLadder() {
        return this.tile.isLadder;
    }
    
    @Override
    public void setIsPassible(final boolean bo) {
        this.tile.isPassible = bo;
        this.tile.needsClientUpdate = true;
    }
    
    @Override
    public boolean getIsPassible() {
        return this.tile.isPassible;
    }
    
    @Override
    public void setLight(final int value) {
        this.tile.setLightValue(value);
    }
    
    @Override
    public int getLight() {
        return this.tile.lightValue;
    }
    
    @Override
    public void setScale(final float x, final float y, final float z) {
        this.tile.setScale(x, y, z);
    }
    
    @Override
    public float getScaleX() {
        return this.tile.scaleX;
    }
    
    @Override
    public float getScaleY() {
        return this.tile.scaleY;
    }
    
    @Override
    public float getScaleZ() {
        return this.tile.scaleZ;
    }
    
    @Override
    public void setRotation(final int x, final int y, final int z) {
        this.tile.setRotation(x % 360, y % 360, z % 360);
    }
    
    @Override
    public int getRotationX() {
        return this.tile.rotationX;
    }
    
    @Override
    public int getRotationY() {
        return this.tile.rotationY;
    }
    
    @Override
    public int getRotationZ() {
        return this.tile.rotationZ;
    }
    
    @Override
    public float getHardness() {
        return this.tile.blockHardness;
    }
    
    @Override
    public void setHardness(final float hardness) {
        this.tile.blockHardness = hardness;
    }
    
    @Override
    public float getResistance() {
        return this.tile.blockResistance;
    }
    
    @Override
    public void setResistance(final float resistance) {
        this.tile.blockResistance = resistance;
    }
    
    @Override
    public String executeCommand(final String command) {
        if (!this.tile.func_145831_w().func_73046_m().func_82356_Z()) {
            throw new CustomNPCsException("Command blocks need to be enabled to executeCommands", new Object[0]);
        }
        final FakePlayer player = EntityNPCInterface.CommandPlayer;
        player.func_70029_a(this.tile.func_145831_w());
        player.func_70107_b((double)this.getX(), (double)this.getY(), (double)this.getZ());
        return NoppesUtilServer.runCommand(this.tile.func_145831_w(), this.tile.func_174877_v(), "ScriptBlock: " + this.tile.func_174877_v(), command, null, (ICommandSender)player);
    }
    
    @Override
    public ITextPlane getTextPlane() {
        return this.tile.text1;
    }
    
    @Override
    public ITextPlane getTextPlane2() {
        return this.tile.text2;
    }
    
    @Override
    public ITextPlane getTextPlane3() {
        return this.tile.text3;
    }
    
    @Override
    public ITextPlane getTextPlane4() {
        return this.tile.text4;
    }
    
    @Override
    public ITextPlane getTextPlane5() {
        return this.tile.text5;
    }
    
    @Override
    public ITextPlane getTextPlane6() {
        return this.tile.text6;
    }
    
    @Override
    public ITimers getTimers() {
        return this.tile.timers;
    }
    
    @Override
    protected void setTile(final TileEntity tile) {
        this.tile = (TileScripted)tile;
        super.setTile(tile);
    }
}
