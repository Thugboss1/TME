// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.proxy;

import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.server.MinecraftServer;
import binnie.core.liquid.FluidType;
import net.minecraft.block.Block;
import binnie.core.network.packet.MessageBase;
import binnie.core.network.packet.MessageUpdate;
import binnie.core.network.BinnieCorePacketID;
import binnie.core.network.INetworkedEntity;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.AbstractMod;
import net.minecraft.util.ResourceLocation;

public abstract class BinnieProxy extends BinnieModProxy implements IBinnieProxy
{
    private short uniqueTextureUID;
    
    public BinnieProxy() {
        this.uniqueTextureUID = 1200;
    }
    
    public boolean checkTexture(final ResourceLocation location) {
        return false;
    }
    
    @Override
    public void openGui(final AbstractMod mod, final int id, final EntityPlayer player, final BlockPos pos) {
        player.openGui(mod.getMod(), id, player.field_70170_p, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public TextureAtlasSprite getTextureAtlasSprite(final ResourceLocation location) {
        throw new UnsupportedOperationException("Cannot call getTextureAtlasSprite on server side");
    }
    
    @Override
    public boolean needsTagCompoundSynched(final Item item) {
        return item.func_77651_p();
    }
    
    @Override
    public World getWorld() {
        return this.getServer().func_130014_f_();
    }
    
    @Override
    public Minecraft getMinecraftInstance() {
        throw new UnsupportedOperationException("Cannot call getMinecraftInstance on server side");
    }
    
    @Override
    public boolean isClient() {
        return false;
    }
    
    @Override
    public boolean isServer() {
        return true;
    }
    
    @Override
    public File getDirectory() {
        return new File("./");
    }
    
    @Override
    public <T extends TileEntity> void registerTileEntity(final Class<? extends T> tile, final ResourceLocation location, final ClientSupplier<TileEntitySpecialRenderer<T>> rendererSupplier) {
        this.registerTileEntity(tile, location);
    }
    
    @Override
    public void registerTileEntity(final Class<? extends TileEntity> tile, final ResourceLocation location) {
        GameRegistry.registerTileEntity((Class)tile, location);
    }
    
    public void sendNetworkEntityPacket(final INetworkedEntity entity) {
        final MessageUpdate packet = new MessageUpdate(BinnieCorePacketID.NETWORK_ENTITY_UPDATE.ordinal(), entity);
        this.sendToAll(packet);
    }
    
    public void registerSprite(final ResourceLocation location) {
    }
    
    public void registerFluidStateMapper(final Block block, final FluidType fluid) {
    }
    
    public short getUniqueTextureUID() {
        final short uniqueTextureUID = this.uniqueTextureUID;
        this.uniqueTextureUID = (short)(uniqueTextureUID + 1);
        return uniqueTextureUID;
    }
    
    @Override
    public void bindTexture(final ResourceLocation location) {
    }
    
    public void reloadSprites() {
    }
    
    public EntityPlayer getPlayer() {
        throw new UnsupportedOperationException("Cannot call getPlayer on server side");
    }
    
    public MinecraftServer getServer() {
        return FMLCommonHandler.instance().getMinecraftServerInstance();
    }
}
