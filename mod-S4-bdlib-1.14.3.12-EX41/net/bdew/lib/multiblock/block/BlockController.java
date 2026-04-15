// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.block;

import net.bdew.lib.block.BlockTooltip$class;
import net.minecraft.block.material.Material;
import scala.collection.immutable.Iterable$;
import scala.collection.GenTraversableOnce;
import scala.collection.Seq;
import net.bdew.lib.Misc$;
import scala.Predef$;
import scala.collection.immutable.List$;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import scala.Function1;
import net.bdew.lib.multiblock.ResourceProvider;
import scala.Option;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.math.Vec3i;
import scala.Tuple2;
import scala.collection.immutable.IndexedSeq;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.bdew.lib.render.connected.ConnectedTextureBlock$class;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.bdew.lib.block.HasTE$class;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.bdew.lib.block.BaseBlockMixin;
import net.bdew.lib.block.BaseBlockMixin$class;
import scala.collection.immutable.List;
import net.minecraft.item.ItemBlock;
import net.bdew.lib.multiblock.MachineCore;
import scala.reflect.ScalaSignature;
import net.bdew.lib.block.BlockTooltip;
import net.bdew.lib.render.connected.ConnectedTextureBlock;
import net.bdew.lib.block.HasTE;
import net.bdew.lib.block.BaseBlock;
import net.bdew.lib.multiblock.tile.TileController;

@ScalaSignature(bytes = "\u0006\u0001\u0005]f!B\u0001\u0003\u0003\u0003i!a\u0004\"m_\u000e\\7i\u001c8ue>dG.\u001a:\u000b\u0005\r!\u0011!\u00022m_\u000e\\'BA\u0003\u0007\u0003)iW\u000f\u001c;jE2|7m\u001b\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0016\u00059I2#\u0002\u0001\u0010)!\u0002\u0004C\u0001\t\u0013\u001b\u0005\t\"BA\u0002\u0007\u0013\t\u0019\u0012CA\u0005CCN,'\t\\8dWB\u0019\u0001#F\f\n\u0005Y\t\"!\u0002%bgR+\u0005C\u0001\r\u001a\u0019\u0001!QA\u0007\u0001C\u0002m\u0011\u0011\u0001V\t\u00039\t\u0002\"!\b\u0011\u000e\u0003yQ\u0011aH\u0001\u0006g\u000e\fG.Y\u0005\u0003Cy\u0011qAT8uQ&tw\r\u0005\u0002$M5\tAE\u0003\u0002&\t\u0005!A/\u001b7f\u0013\t9CE\u0001\bUS2,7i\u001c8ue>dG.\u001a:\u0011\u0005%rS\"\u0001\u0016\u000b\u0005-b\u0013!C2p]:,7\r^3e\u0015\tic!\u0001\u0004sK:$WM]\u0005\u0003_)\u0012QcQ8o]\u0016\u001cG/\u001a3UKb$XO]3CY>\u001c7\u000e\u0005\u0002\u0011c%\u0011!'\u0005\u0002\r\u00052|7m\u001b+p_2$\u0018\u000e\u001d\u0005\ni\u0001\u0011\t\u0011)A\u0005kq\nAA\\1nKB\u0011a'\u000f\b\u0003;]J!\u0001\u000f\u0010\u0002\rA\u0013X\rZ3g\u0013\tQ4H\u0001\u0004TiJLgn\u001a\u0006\u0003qyI!\u0001\u000e\n\t\u0011y\u0002!\u0011!Q\u0001\n}\n\u0001\"\\1uKJL\u0017\r\u001c\t\u0003\u0001\u0016k\u0011!\u0011\u0006\u0003}\tS!aA\"\u000b\u0005\u0011S\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t1\u0015I\u0001\u0005NCR,'/[1m\u0011!A\u0005A!b\u0001\n\u0003I\u0015a\u0002+F\u00072\f7o]\u000b\u0002\u0015B\u0019agS\f\n\u00051[$!B\"mCN\u001c\b\u0002\u0003(\u0001\u0005\u0003\u0005\u000b\u0011\u0002&\u0002\u0011Q+5\t\\1tg\u0002BQ\u0001\u0015\u0001\u0005\u0002E\u000ba\u0001P5oSRtD\u0003\u0002*U+Z\u00032a\u0015\u0001\u0018\u001b\u0005\u0011\u0001\"\u0002\u001bP\u0001\u0004)\u0004\"\u0002 P\u0001\u0004y\u0004\"\u0002%P\u0001\u0004Q\u0005\"\u0003-\u0001\u0001\u0004\u0005\r\u0011\"\u0001Z\u0003\u001di\u0017m\u00195j]\u0016,\u0012A\u0017\t\u00037rk\u0011\u0001B\u0005\u0003;\u0012\u00111\"T1dQ&tWmQ8sK\"Iq\f\u0001a\u0001\u0002\u0004%\t\u0001Y\u0001\f[\u0006\u001c\u0007.\u001b8f?\u0012*\u0017\u000f\u0006\u0002bIB\u0011QDY\u0005\u0003Gz\u0011A!\u00168ji\"9QMXA\u0001\u0002\u0004Q\u0016a\u0001=%c!1q\r\u0001Q!\ni\u000b\u0001\"\\1dQ&tW\r\t\u0005\u0006S\u00021\tA[\u0001\ne\u0016\u001cx.\u001e:dKN,\u0012a\u001b\t\u000372L!!\u001c\u0003\u0003!I+7o\\;sG\u0016\u0004&o\u001c<jI\u0016\u0014\b\"B8\u0001\t\u0003\u0002\u0018A\u00032sK\u0006\\'\t\\8dWR)\u0011-\u001d=\u0002\u0006!)!O\u001ca\u0001g\u0006)qo\u001c:mIB\u0011AO^\u0007\u0002k*\u0011!oQ\u0005\u0003oV\u0014QaV8sY\u0012DQ!\u001f8A\u0002i\f1\u0001]8t!\rY\u0018\u0011A\u0007\u0002y*\u0011QP`\u0001\u0005[\u0006$\bN\u0003\u0002\u0000\u0007\u0006!Q\u000f^5m\u0013\r\t\u0019\u0001 \u0002\t\u00052|7m\u001b)pg\"9\u0011q\u00018A\u0002\u0005%\u0011!B:uCR,\u0007\u0003BA\u0006\u0003\u001fi!!!\u0004\u000b\u0007\u0005\u001d!)\u0003\u0003\u0002\u0012\u00055!aC%CY>\u001c7n\u0015;bi\u0016Dq!!\u0006\u0001\t\u0003\n9\"\u0001\u0006dC:\u001cuN\u001c8fGR$\u0002\"!\u0007\u0002 \u0005\u001d\u00121\u0006\t\u0004;\u0005m\u0011bAA\u000f=\t9!i\\8mK\u0006t\u0007b\u0002:\u0002\u0014\u0001\u0007\u0011\u0011\u0005\t\u0004i\u0006\r\u0012bAA\u0013k\na\u0011J\u00117pG.\f5mY3tg\"9\u0011\u0011FA\n\u0001\u0004Q\u0018AB8sS\u001eLg\u000eC\u0004\u0002.\u0005M\u0001\u0019\u0001>\u0002\rQ\f'oZ3u\u0011\u001d\t\t\u0004\u0001C!\u0003g\t\u0001c\u001c8CY>\u001c7.Q2uSZ\fG/\u001a3\u0015)\u0005e\u0011QGA\u001c\u0003s\tY$!\u0014\u0002Z\u0005\r\u0014QNA9\u0011\u0019\u0011\u0018q\u0006a\u0001g\"1\u00110a\fA\u0002iD\u0001\"a\u0002\u00020\u0001\u0007\u0011\u0011\u0002\u0005\t\u0003{\ty\u00031\u0001\u0002@\u00051\u0001\u000f\\1zKJ\u0004B!!\u0011\u0002J5\u0011\u00111\t\u0006\u0005\u0003{\t)EC\u0002\u0002H\r\u000ba!\u001a8uSRL\u0018\u0002BA&\u0003\u0007\u0012A\"\u00128uSRL\b\u000b\\1zKJD\u0001\"a\u0014\u00020\u0001\u0007\u0011\u0011K\u0001\u0005Q\u0006tG\r\u0005\u0003\u0002T\u0005US\"\u0001@\n\u0007\u0005]cP\u0001\u0005F]Vl\u0007*\u00198e\u0011!\tY&a\fA\u0002\u0005u\u0013\u0001B:jI\u0016\u0004B!a\u0015\u0002`%\u0019\u0011\u0011\r@\u0003\u0015\u0015sW/\u001c$bG&tw\r\u0003\u0005\u0002f\u0005=\u0002\u0019AA4\u0003\u0011A\u0017\u000e\u001e-\u0011\u0007u\tI'C\u0002\u0002ly\u0011QA\u00127pCRD\u0001\"a\u001c\u00020\u0001\u0007\u0011qM\u0001\u0005Q&$\u0018\f\u0003\u0005\u0002t\u0005=\u0002\u0019AA4\u0003\u0011A\u0017\u000e\u001e.\t\u000f\u0005]\u0004\u0001\"\u0011\u0002z\u0005Qq-\u001a;U_>dG/\u001b9\u0015\u0011\u0005m\u00141SAR\u0003K\u0003R!! \u0002\u000eVrA!a \u0002\n:!\u0011\u0011QAD\u001b\t\t\u0019IC\u0002\u0002\u00062\ta\u0001\u0010:p_Rt\u0014\"A\u0010\n\u0007\u0005-e$A\u0004qC\u000e\\\u0017mZ3\n\t\u0005=\u0015\u0011\u0013\u0002\u0005\u0019&\u001cHOC\u0002\u0002\fzA\u0001\"!&\u0002v\u0001\u0007\u0011qS\u0001\u0006gR\f7m\u001b\t\u0005\u00033\u000by*\u0004\u0002\u0002\u001c*\u0019\u0011QT\"\u0002\t%$X-\\\u0005\u0005\u0003C\u000bYJA\u0005Ji\u0016l7\u000b^1dW\"1!/!\u001eA\u0002MD\u0001\"a*\u0002v\u0001\u0007\u0011\u0011V\u0001\u0006M2\fwm\u001d\t\u0005\u0003W\u000b\u0019,\u0004\u0002\u0002.*\u0019q0a,\u000b\u0007\u0005E6)\u0001\u0004dY&,g\u000e^\u0005\u0005\u0003k\u000biK\u0001\u0007J)>|G\u000e^5q\r2\fw\r")
public abstract class BlockController<T extends TileController> extends BaseBlock implements HasTE<T>, ConnectedTextureBlock, BlockTooltip
{
    private final Class<T> TEClass;
    private MachineCore machine;
    private final ItemBlock itemBlockInstance;
    
    @Override
    public ItemBlock itemBlockInstance() {
        return this.itemBlockInstance;
    }
    
    @Override
    public void net$bdew$lib$block$BlockTooltip$_setter_$itemBlockInstance_$eq(final ItemBlock x$1) {
        this.itemBlockInstance = x$1;
    }
    
    @Override
    public List<IUnlistedProperty<?>> getUnlistedProperties() {
        return (List<IUnlistedProperty<?>>)ConnectedTextureBlock$class.getUnlistedProperties(this);
    }
    
    @Override
    public IExtendedBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return ConnectedTextureBlock$class.getExtendedState(this, state, world, pos);
    }
    
    @Override
    public IndexedSeq<Tuple2<Vec3i, Object>> getConnections(final IBlockAccess world, final BlockPos pos) {
        return (IndexedSeq<Tuple2<Vec3i, Object>>)ConnectedTextureBlock$class.getConnections(this, world, pos);
    }
    
    @Override
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return ConnectedTextureBlock$class.canRenderInLayer(this, state, layer);
    }
    
    @Override
    public TileEntity func_149915_a(final World world, final int meta) {
        return HasTE$class.createNewTileEntity(this, world, meta);
    }
    
    @Override
    public Object getTE(final World w, final BlockPos pos) {
        return HasTE$class.getTE(this, w, pos);
    }
    
    @Override
    public Option<T> getTE(final IBlockAccess w, final BlockPos pos) {
        return (Option<T>)HasTE$class.getTE(this, w, pos);
    }
    
    @Override
    public IExtendedBlockState getExtendedStateFromTE(final IExtendedBlockState state, final IBlockAccess world, final BlockPos pos, final Object te) {
        return HasTE$class.getExtendedStateFromTE(this, state, world, pos, te);
    }
    
    @Override
    public Class<T> TEClass() {
        return this.TEClass;
    }
    
    public MachineCore machine() {
        return this.machine;
    }
    
    public void machine_$eq(final MachineCore x$1) {
        this.machine = x$1;
    }
    
    public abstract ResourceProvider resources();
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        ((TileController)this.getTE(world, pos)).onBreak();
        super.func_180663_b(world, pos, state);
    }
    
    @Override
    public boolean canConnect(final IBlockAccess world, final BlockPos origin, final BlockPos target) {
        return this.getTE(world, origin).exists((Function1)new BlockController$$anonfun$canConnect.BlockController$$anonfun$canConnect$1(this, target));
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            return false;
        }
        if (world.field_72995_K) {
            return true;
        }
        ((TileController)this.getTE(world, pos)).onClick(player);
        return true;
    }
    
    @Override
    public List<String> getTooltip(final ItemStack stack, final World world, final ITooltipFlag flags) {
        return (List<String>)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { Misc$.MODULE$.toLocal("bdlib.multiblock.tip.controller") })).$plus$plus((GenTraversableOnce)this.machine().modules().withFilter((Function1)new BlockController$$anonfun$getTooltip.BlockController$$anonfun$getTooltip$1(this)).map((Function1)new BlockController$$anonfun$getTooltip.BlockController$$anonfun$getTooltip$2(this), Iterable$.MODULE$.canBuildFrom()), List$.MODULE$.canBuildFrom());
    }
    
    public BlockController(final String name, final Material material, final Class<T> TEClass) {
        this.TEClass = TEClass;
        super(name, material);
        HasTE$class.$init$(this);
        ConnectedTextureBlock$class.$init$(this);
        BlockTooltip$class.$init$(this);
    }
}
