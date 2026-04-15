// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.tiles;

import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketTileStream;
import net.minecraft.entity.EntityLiving;
import forestry.core.utils.Log;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import forestry.api.lepidopterology.IButterflyGenome;
import forestry.core.utils.ItemStackUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.network.NetworkManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.NBTUtilForestry;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.core.owner.IOwnerHandler;
import forestry.api.genetics.IAllele;
import com.google.common.base.Preconditions;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTBase;
import forestry.lepidopterology.genetics.Butterfly;
import net.minecraft.nbt.NBTTagCompound;
import forestry.lepidopterology.genetics.ButterflyDefinition;
import forestry.api.lepidopterology.IButterfly;
import forestry.core.owner.OwnerHandler;
import forestry.api.lepidopterology.IButterflyCocoon;
import forestry.core.owner.IOwnedTile;
import forestry.core.network.IStreamable;
import net.minecraft.tileentity.TileEntity;

public class TileCocoon extends TileEntity implements IStreamable, IOwnedTile, IButterflyCocoon
{
    private final OwnerHandler ownerHandler;
    private int age;
    private int maturationTime;
    private IButterfly caterpillar;
    private boolean isSolid;
    
    public TileCocoon() {
        this.ownerHandler = new OwnerHandler();
        this.caterpillar = ButterflyDefinition.CabbageWhite.getIndividual();
    }
    
    public TileCocoon(final boolean isSolid) {
        this.ownerHandler = new OwnerHandler();
        this.caterpillar = ButterflyDefinition.CabbageWhite.getIndividual();
        this.isSolid = isSolid;
        if (isSolid) {
            this.age = 2;
        }
    }
    
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        if (nbttagcompound.func_74764_b("Caterpillar")) {
            this.caterpillar = new Butterfly(nbttagcompound.func_74775_l("Caterpillar"));
        }
        this.ownerHandler.readFromNBT(nbttagcompound);
        this.age = nbttagcompound.func_74762_e("Age");
        this.maturationTime = nbttagcompound.func_74762_e("CATMAT");
        this.isSolid = nbttagcompound.func_74767_n("isSolid");
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        final NBTTagCompound subcompound = new NBTTagCompound();
        this.caterpillar.writeToNBT(subcompound);
        nbttagcompound.func_74782_a("Caterpillar", (NBTBase)subcompound);
        this.ownerHandler.writeToNBT(nbttagcompound);
        nbttagcompound.func_74768_a("Age", this.age);
        nbttagcompound.func_74768_a("CATMAT", this.maturationTime);
        nbttagcompound.func_74757_a("isSolid", this.isSolid);
        return nbttagcompound;
    }
    
    public void writeData(final PacketBufferForestry data) {
        final IButterfly caterpillar = this.getCaterpillar();
        final String speciesUID = caterpillar.getIdent();
        data.func_180714_a(speciesUID);
        data.writeInt(this.age);
    }
    
    public void readData(final PacketBufferForestry data) {
        final String speciesUID = data.readString();
        final IButterfly caterpillar = getButterfly(speciesUID);
        this.setCaterpillar(caterpillar);
        this.age = data.readInt();
    }
    
    private static IButterfly getButterfly(final String speciesUID) {
        final IAllele[] butterflyTemplate = ButterflyManager.butterflyRoot.getTemplate(speciesUID);
        Preconditions.checkNotNull((Object)butterflyTemplate, "Could not find butterfly template for species: %s", (Object)speciesUID);
        return ButterflyManager.butterflyRoot.templateAsIndividual(butterflyTemplate);
    }
    
    public IOwnerHandler getOwnerHandler() {
        return this.ownerHandler;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return !Block.func_149680_a(oldState.func_177230_c(), newSate.func_177230_c());
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 0, this.func_189517_E_());
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = super.func_189517_E_();
        return NBTUtilForestry.writeStreamableToNbt(this, tag);
    }
    
    @SideOnly(Side.CLIENT)
    public void handleUpdateTag(final NBTTagCompound tag) {
        final int oldAge = this.age;
        super.handleUpdateTag(tag);
        NBTUtilForestry.readStreamableFromNbt(this, tag);
        if (oldAge != this.age) {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        final NBTTagCompound nbt = pkt.func_148857_g();
        this.handleUpdateTag(nbt);
    }
    
    public void onBlockTick() {
        ++this.maturationTime;
        final IButterflyGenome caterpillarGenome = this.caterpillar.getGenome();
        final int caterpillarMatureTime = Math.round(caterpillarGenome.getLifespan() / (float)(caterpillarGenome.getFertility() * 2));
        if (this.maturationTime >= caterpillarMatureTime) {
            if (this.age < 2) {
                ++this.age;
                this.maturationTime = 0;
                final IBlockState blockState = this.field_145850_b.func_180495_p(this.field_174879_c);
                this.field_145850_b.func_184138_a(this.field_174879_c, blockState, blockState, 0);
            }
            else if (this.caterpillar.canTakeFlight(this.field_145850_b, this.func_174877_v().func_177958_n(), this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p())) {
                final NonNullList<ItemStack> cocoonDrops = this.caterpillar.getCocoonDrop(this);
                for (final ItemStack drop : cocoonDrops) {
                    ItemStackUtil.dropItemStackAsEntity(drop, this.field_145850_b, this.field_174879_c);
                }
                this.field_145850_b.func_175698_g(this.func_174877_v());
                attemptButterflySpawn(this.field_145850_b, this.caterpillar, this.func_174877_v());
            }
        }
    }
    
    private boolean isListEmpty(final NonNullList<ItemStack> cocoonDrops) {
        if (cocoonDrops.isEmpty()) {
            return true;
        }
        for (final ItemStack stack : cocoonDrops) {
            if (!stack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    private static void attemptButterflySpawn(final World world, final IButterfly butterfly, final BlockPos pos) {
        final EntityLiving entityLiving = ButterflyManager.butterflyRoot.spawnButterflyInWorld(world, butterfly.copy(), pos.func_177958_n(), pos.func_177956_o() + 0.1f, pos.func_177952_p());
        Log.trace("A caterpillar '%s' hatched at %s/%s/%s.", butterfly.getDisplayName(), pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public BlockPos getCoordinates() {
        return this.func_174877_v();
    }
    
    public IButterfly getCaterpillar() {
        return this.caterpillar;
    }
    
    public void setCaterpillar(final IButterfly butterfly) {
        this.caterpillar = butterfly;
        this.sendNetworkUpdate();
    }
    
    private void sendNetworkUpdate() {
        NetworkUtil.sendNetworkPacket(new PacketTileStream((T)this), this.field_174879_c, this.field_145850_b);
    }
    
    public int getAge() {
        return this.age;
    }
    
    public void setAge(final int age) {
        this.age = age;
    }
    
    public NonNullList<ItemStack> getCocoonDrops() {
        return this.caterpillar.getCocoonDrop(this);
    }
    
    public boolean isSolid() {
        return this.isSolid;
    }
}
