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
import scala.runtime.BoxedUnit;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import scala.Function1;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.bdew.lib.multiblock.Tools$;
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
import net.bdew.lib.config.MachineManagerMultiblock;
import scala.reflect.ScalaSignature;
import net.bdew.lib.block.BlockTooltip;
import net.bdew.lib.render.connected.ConnectedTextureBlock;
import net.bdew.lib.block.HasTE;
import net.bdew.lib.block.BaseBlock;
import net.bdew.lib.multiblock.tile.TileModule;

@ScalaSignature(bytes = "\u0006\u0001\u0005}h!B\u0001\u0003\u0003\u0003i!a\u0003\"m_\u000e\\Wj\u001c3vY\u0016T!a\u0001\u0003\u0002\u000b\tdwnY6\u000b\u0005\u00151\u0011AC7vYRL'\r\\8dW*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001)\"AD\r\u0014\u000b\u0001yA\u0003\u000b\u0019\u0011\u0005A\u0011R\"A\t\u000b\u0005\r1\u0011BA\n\u0012\u0005%\u0011\u0015m]3CY>\u001c7\u000eE\u0002\u0011+]I!AF\t\u0003\u000b!\u000b7\u000fV#\u0011\u0005aIB\u0002\u0001\u0003\u00065\u0001\u0011\ra\u0007\u0002\u0002)F\u0011AD\t\t\u0003;\u0001j\u0011A\b\u0006\u0002?\u0005)1oY1mC&\u0011\u0011E\b\u0002\b\u001d>$\b.\u001b8h!\t\u0019c%D\u0001%\u0015\t)C!\u0001\u0003uS2,\u0017BA\u0014%\u0005)!\u0016\u000e\\3N_\u0012,H.\u001a\t\u0003S9j\u0011A\u000b\u0006\u0003W1\n\u0011bY8o]\u0016\u001cG/\u001a3\u000b\u000552\u0011A\u0002:f]\u0012,'/\u0003\u00020U\t)2i\u001c8oK\u000e$X\r\u001a+fqR,(/\u001a\"m_\u000e\\\u0007C\u0001\t2\u0013\t\u0011\u0014C\u0001\u0007CY>\u001c7\u000eV8pYRL\u0007\u000fC\u00055\u0001\t\u0005\t\u0015!\u00036y\u0005!a.Y7f!\t1\u0014H\u0004\u0002\u001eo%\u0011\u0001HH\u0001\u0007!J,G-\u001a4\n\u0005iZ$AB*ue&twM\u0003\u00029=%\u0011AG\u0005\u0005\t}\u0001\u0011)\u0019!C\u0001\u007f\u0005!1.\u001b8e+\u0005)\u0004\u0002C!\u0001\u0005\u0003\u0005\u000b\u0011B\u001b\u0002\u000b-Lg\u000e\u001a\u0011\t\u0011\r\u0003!\u0011!Q\u0001\n\u0011\u000b\u0001\"\\1uKJL\u0017\r\u001c\t\u0003\u000b*k\u0011A\u0012\u0006\u0003\u0007\u001eS!a\u0001%\u000b\u0005%S\u0011!C7j]\u0016\u001c'/\u00194u\u0013\tYeI\u0001\u0005NCR,'/[1m\u0011!i\u0005A!b\u0001\n\u0003q\u0015a\u0002+F\u00072\f7o]\u000b\u0002\u001fB\u0019a\u0007U\f\n\u0005E[$!B\"mCN\u001c\b\u0002C*\u0001\u0005\u0003\u0005\u000b\u0011B(\u0002\u0011Q+5\t\\1tg\u0002B\u0001\"\u0016\u0001\u0003\u0006\u0004%\tAV\u0001\t[\u0006\u001c\u0007.\u001b8fgV\tq\u000b\u0005\u0002Y76\t\u0011L\u0003\u0002[\r\u000511m\u001c8gS\u001eL!\u0001X-\u000315\u000b7\r[5oK6\u000bg.Y4fe6+H\u000e^5cY>\u001c7\u000e\u0003\u0005_\u0001\t\u0005\t\u0015!\u0003X\u0003%i\u0017m\u00195j]\u0016\u001c\b\u0005C\u0003a\u0001\u0011\u0005\u0011-\u0001\u0004=S:LGO\u0010\u000b\u0007E\u0012,gm\u001a5\u0011\u0007\r\u0004q#D\u0001\u0003\u0011\u0015!t\f1\u00016\u0011\u0015qt\f1\u00016\u0011\u0015\u0019u\f1\u0001E\u0011\u0015iu\f1\u0001P\u0011\u0015)v\f1\u0001X\u0011\u0015Q\u0007A\"\u0001l\u0003%\u0011Xm]8ve\u000e,7/F\u0001m!\tig.D\u0001\u0005\u0013\tyGA\u0001\tSKN|WO]2f!J|g/\u001b3fe\")\u0011\u000f\u0001C!e\u0006y1-\u00198QY\u0006\u001cWM\u00117pG.\fE\u000fF\u0002tmv\u0004\"!\b;\n\u0005Ut\"a\u0002\"p_2,\u0017M\u001c\u0005\u0006oB\u0004\r\u0001_\u0001\u0006o>\u0014H\u000e\u001a\t\u0003snl\u0011A\u001f\u0006\u0003o\"K!\u0001 >\u0003\u000b]{'\u000f\u001c3\t\u000by\u0004\b\u0019A@\u0002\u0007A|7\u000f\u0005\u0003\u0002\u0002\u0005-QBAA\u0002\u0015\u0011\t)!a\u0002\u0002\t5\fG\u000f\u001b\u0006\u0004\u0003\u0013A\u0015\u0001B;uS2LA!!\u0004\u0002\u0004\tA!\t\\8dWB{7\u000fC\u0004\u0002\u0012\u0001!\t%a\u0005\u0002\u001f=t'\t\\8dWBc\u0017mY3e\u0005f$B\"!\u0006\u0002\u001c\u0005u\u0011qDA\u0017\u0003{\u00012!HA\f\u0013\r\tIB\b\u0002\u0005+:LG\u000f\u0003\u0004x\u0003\u001f\u0001\r\u0001\u001f\u0005\u0007}\u0006=\u0001\u0019A@\t\u0011\u0005\u0005\u0012q\u0002a\u0001\u0003G\tQa\u001d;bi\u0016\u0004B!!\n\u0002*5\u0011\u0011q\u0005\u0006\u0004\u0003C9\u0015\u0002BA\u0016\u0003O\u00111\"\u0013\"m_\u000e\\7\u000b^1uK\"A\u0011qFA\b\u0001\u0004\t\t$\u0001\u0004qY\u0006\u001cWM\u001d\t\u0005\u0003g\tI$\u0004\u0002\u00026)\u0019\u0011q\u0007%\u0002\r\u0015tG/\u001b;z\u0013\u0011\tY$!\u000e\u0003!\u0015sG/\u001b;z\u0019&4\u0018N\\4CCN,\u0007\u0002CA \u0003\u001f\u0001\r!!\u0011\u0002\u000bM$\u0018mY6\u0011\t\u0005\r\u0013\u0011J\u0007\u0003\u0003\u000bR1!a\u0012I\u0003\u0011IG/Z7\n\t\u0005-\u0013Q\t\u0002\n\u0013R,Wn\u0015;bG.Dq!a\u0014\u0001\t\u0003\n\t&A\boK&<\u0007NY8s\u0007\"\fgnZ3e)1\t)\"a\u0015\u0002V\u0005]\u0013\u0011LA2\u0011!\t\t#!\u0014A\u0002\u0005\r\u0002BB<\u0002N\u0001\u0007\u0001\u0010\u0003\u0004\u007f\u0003\u001b\u0002\ra \u0005\b\u0007\u00055\u0003\u0019AA.!\u0011\ti&a\u0018\u000e\u0003\u001dK1!!\u0019H\u0005\u0015\u0011En\\2l\u0011\u001d\t)'!\u0014A\u0002}\fqA\u001a:p[B{7\u000fC\u0004\u0002j\u0001!\t%a\u001b\u0002\u0015\t\u0014X-Y6CY>\u001c7\u000e\u0006\u0005\u0002\u0016\u00055\u0014qNA9\u0011\u00199\u0018q\ra\u0001q\"1a0a\u001aA\u0002}D\u0001\"!\t\u0002h\u0001\u0007\u00111\u0005\u0005\b\u0003k\u0002A\u0011IA<\u0003)\u0019\u0017M\\\"p]:,7\r\u001e\u000b\bg\u0006e\u0014\u0011QAC\u0011\u001d9\u00181\u000fa\u0001\u0003w\u00022!_A?\u0013\r\tyH\u001f\u0002\r\u0013\ncwnY6BG\u000e,7o\u001d\u0005\b\u0003\u0007\u000b\u0019\b1\u0001\u0000\u0003\u0019y'/[4j]\"9\u0011qQA:\u0001\u0004y\u0018A\u0002;be\u001e,G\u000fC\u0004\u0002\f\u0002!\t%!$\u0002!=t'\t\\8dW\u0006\u001bG/\u001b<bi\u0016$GcE:\u0002\u0010\u0006E\u00151SAK\u0003G\u000by+!/\u0002D\u0006\u001d\u0007BB<\u0002\n\u0002\u0007\u0001\u0010\u0003\u0004\u007f\u0003\u0013\u0003\ra \u0005\t\u0003C\tI\t1\u0001\u0002$!A\u0011qSAE\u0001\u0004\tI*\u0001\u0004qY\u0006LXM\u001d\t\u0005\u00037\u000by*\u0004\u0002\u0002\u001e*!\u0011qSA\u001b\u0013\u0011\t\t+!(\u0003\u0019\u0015sG/\u001b;z!2\f\u00170\u001a:\t\u0011\u0005\u0015\u0016\u0011\u0012a\u0001\u0003O\u000bA\u0001[1oIB!\u0011\u0011VAV\u001b\t\t9!\u0003\u0003\u0002.\u0006\u001d!\u0001C#ok6D\u0015M\u001c3\t\u0011\u0005E\u0016\u0011\u0012a\u0001\u0003g\u000bAa]5eKB!\u0011\u0011VA[\u0013\u0011\t9,a\u0002\u0003\u0015\u0015sW/\u001c$bG&tw\r\u0003\u0005\u0002<\u0006%\u0005\u0019AA_\u0003\u0011A\u0017\u000e\u001e-\u0011\u0007u\ty,C\u0002\u0002Bz\u0011QA\u00127pCRD\u0001\"!2\u0002\n\u0002\u0007\u0011QX\u0001\u0005Q&$\u0018\f\u0003\u0005\u0002J\u0006%\u0005\u0019AA_\u0003\u0011A\u0017\u000e\u001e.\t\u000f\u00055\u0007\u0001\"\u0011\u0002P\u0006Qq-\u001a;U_>dG/\u001b9\u0015\u0011\u0005E\u0017\u0011^Av\u0003[\u0004R!a5\u0002dVrA!!6\u0002`:!\u0011q[Ao\u001b\t\tINC\u0002\u0002\\2\ta\u0001\u0010:p_Rt\u0014\"A\u0010\n\u0007\u0005\u0005h$A\u0004qC\u000e\\\u0017mZ3\n\t\u0005\u0015\u0018q\u001d\u0002\u0005\u0019&\u001cHOC\u0002\u0002bzA\u0001\"a\u0010\u0002L\u0002\u0007\u0011\u0011\t\u0005\u0007o\u0006-\u0007\u0019\u0001=\t\u0011\u0005=\u00181\u001aa\u0001\u0003c\fQA\u001a7bON\u0004B!a=\u0002|6\u0011\u0011Q\u001f\u0006\u0005\u0003\u0013\t9PC\u0002\u0002z\"\u000baa\u00197jK:$\u0018\u0002BA\u007f\u0003k\u0014A\"\u0013+p_2$\u0018\u000e\u001d$mC\u001e\u0004")
public abstract class BlockModule<T extends TileModule> extends BaseBlock implements HasTE<T>, ConnectedTextureBlock, BlockTooltip
{
    private final String kind;
    private final Class<T> TEClass;
    private final MachineManagerMultiblock machines;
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
    
    public String kind() {
        return this.kind;
    }
    
    @Override
    public Class<T> TEClass() {
        return this.TEClass;
    }
    
    public MachineManagerMultiblock machines() {
        return this.machines;
    }
    
    public abstract ResourceProvider resources();
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        return Tools$.MODULE$.findConnections(world, pos, this.kind()).size() <= 1;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        ((TileModule)this.getTE(world, pos)).tryConnect();
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        ((TileModule)this.getTE(world, pos)).tryConnect();
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        ((TileModule)this.getTE(world, pos)).onBreak();
        super.func_180663_b(world, pos, state);
    }
    
    @Override
    public boolean canConnect(final IBlockAccess world, final BlockPos origin, final BlockPos target) {
        return this.getTE(world, origin).exists((Function1)new BlockModule$$anonfun$canConnect.BlockModule$$anonfun$canConnect$1(this, world, target));
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            return false;
        }
        if (world.field_72995_K) {
            return true;
        }
        final TileModule te = (TileModule)this.getTE(world, pos);
        if (DataSlotVal$.MODULE$.slot2val((DataSlotVal<Option>)te.connected()).isDefined()) {
            final BlockPos p = (BlockPos)DataSlotVal$.MODULE$.slot2val((DataSlotVal<Option>)te.connected()).get();
            final IBlockState bs = world.func_180495_p(p);
            BoxesRunTime.boxToBoolean(bs.func_177230_c().func_180639_a(world, p, bs, player, hand, side, 0.0f, 0.0f, 0.0f));
        }
        else {
            player.func_146105_b((ITextComponent)new TextComponentTranslation("bdlib.multiblock.notconnected", new Object[0]), true);
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        return true;
    }
    
    @Override
    public List<String> getTooltip(final ItemStack stack, final World world, final ITooltipFlag flags) {
        return (List<String>)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { Misc$.MODULE$.toLocal("bdlib.multiblock.tip.module") })).$plus$plus((GenTraversableOnce)this.machines().getMachinesForBlock(this).withFilter((Function1)new BlockModule$$anonfun$getTooltip.BlockModule$$anonfun$getTooltip$1(this)).map((Function1)new BlockModule$$anonfun$getTooltip.BlockModule$$anonfun$getTooltip$2(this), Iterable$.MODULE$.canBuildFrom()), List$.MODULE$.canBuildFrom());
    }
    
    public BlockModule(final String name, final String kind, final Material material, final Class<T> TEClass, final MachineManagerMultiblock machines) {
        this.kind = kind;
        this.TEClass = TEClass;
        this.machines = machines;
        super(name, material);
        HasTE$class.$init$(this);
        ConnectedTextureBlock$class.$init$(this);
        BlockTooltip$class.$init$(this);
    }
}
