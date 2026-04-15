// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.tiles;

import forestry.api.arboriculture.TreeManager;
import forestry.core.network.PacketBufferForestry;
import forestry.core.utils.BlockUtil;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCocoa;
import forestry.api.genetics.IFruitFamily;
import net.minecraft.network.NetworkManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.NBTUtilForestry;
import javax.annotation.Nullable;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.util.NonNullList;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.item.ItemStack;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.arboriculture.IAlleleFruit;
import forestry.api.arboriculture.ITreeGenome;
import forestry.core.network.IStreamable;
import forestry.api.genetics.IFruitBearer;
import net.minecraft.tileentity.TileEntity;

public class TileFruitPod extends TileEntity implements IFruitBearer, IStreamable
{
    private static final short MAX_MATURITY = 2;
    private static final ITreeGenome defaultGenome;
    private static final IAlleleFruit defaultAllele;
    private ITreeGenome genome;
    private IAlleleFruit allele;
    private short maturity;
    private float yield;
    
    public TileFruitPod() {
        this.genome = TileFruitPod.defaultGenome;
        this.allele = TileFruitPod.defaultAllele;
    }
    
    public void setProperties(final ITreeGenome genome, final IAlleleFruit allele, final float yield) {
        this.genome = genome;
        this.allele = allele;
        this.yield = yield;
        this.func_70296_d();
    }
    
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        final IAllele stored = AlleleManager.alleleRegistry.getAllele(nbttagcompound.func_74779_i("UID"));
        if (stored instanceof IAlleleFruit) {
            this.allele = (IAlleleFruit)stored;
        }
        else {
            this.allele = TileFruitPod.defaultAllele;
        }
        this.maturity = nbttagcompound.func_74765_d("MT");
        this.yield = nbttagcompound.func_74760_g("SP");
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        nbttagcompound.func_74778_a("UID", this.allele.getUID());
        nbttagcompound.func_74777_a("MT", this.maturity);
        nbttagcompound.func_74776_a("SP", this.yield);
        return nbttagcompound;
    }
    
    public void onBlockTick(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        if (this.canMature() && rand.nextFloat() <= this.yield) {
            this.addRipeness(0.5f);
        }
    }
    
    public boolean canMature() {
        return this.maturity < 2;
    }
    
    public short getMaturity() {
        return this.maturity;
    }
    
    public ItemStack getPickBlock() {
        final Map<ItemStack, Float> products = this.allele.getProvider().getProducts();
        ItemStack pickBlock = ItemStack.field_190927_a;
        Float maxChance = 0.0f;
        for (final Map.Entry<ItemStack, Float> product : products.entrySet()) {
            if (maxChance < product.getValue()) {
                maxChance = product.getValue();
                pickBlock = product.getKey().func_77946_l();
            }
        }
        pickBlock.func_190920_e(1);
        return pickBlock;
    }
    
    public NonNullList<ItemStack> getDrops() {
        return this.allele.getProvider().getFruits(this.genome, this.field_145850_b, this.func_174877_v(), this.maturity);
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
        super.handleUpdateTag(tag);
        NBTUtilForestry.readStreamableFromNbt(this, tag);
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        super.onDataPacket(net, pkt);
        final NBTTagCompound nbt = pkt.func_148857_g();
        this.handleUpdateTag(nbt);
    }
    
    public boolean hasFruit() {
        return true;
    }
    
    public IFruitFamily getFruitFamily() {
        return this.allele.getProvider().getFamily();
    }
    
    public NonNullList<ItemStack> pickFruit(final ItemStack tool) {
        final NonNullList<ItemStack> fruits = this.getDrops();
        this.maturity = 0;
        final IBlockState oldState = this.field_145850_b.func_180495_p(this.func_174877_v());
        final IBlockState newState = oldState.func_177226_a((IProperty)BlockCocoa.field_176501_a, (Comparable)0);
        BlockUtil.setBlockWithBreakSound(this.field_145850_b, this.func_174877_v(), newState, oldState);
        return fruits;
    }
    
    public float getRipeness() {
        return this.maturity / 2.0f;
    }
    
    public void addRipeness(final float add) {
        final int previousAge = (int)Math.floor(this.maturity);
        this.maturity += (short)(2.0f * add);
        if (this.maturity > 2) {
            this.maturity = 2;
        }
        final int age = (int)Math.floor(this.maturity);
        if (age - previousAge > 0) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.func_174877_v()).func_177226_a((IProperty)BlockCocoa.field_176501_a, (Comparable)age);
            this.field_145850_b.func_175656_a(this.func_174877_v(), state);
        }
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
    
    public void writeData(final PacketBufferForestry data) {
        if (this.allele != TileFruitPod.defaultAllele) {
            data.func_180714_a(this.allele.getUID());
        }
        else {
            data.func_180714_a("");
        }
    }
    
    public void readData(final PacketBufferForestry data) {
        final IAllele stored = AlleleManager.alleleRegistry.getAllele(data.readString());
        if (stored instanceof IAlleleFruit) {
            this.allele = (IAlleleFruit)stored;
        }
        else {
            this.allele = TileFruitPod.defaultAllele;
        }
        this.field_145850_b.func_175704_b(this.func_174877_v(), this.func_174877_v());
    }
    
    static {
        defaultGenome = TreeManager.treeRoot.templateAsGenome(TreeManager.treeRoot.getDefaultTemplate());
        defaultAllele = (IAlleleFruit)AlleleManager.alleleRegistry.getAllele("forestry.fruitCocoa");
    }
}
