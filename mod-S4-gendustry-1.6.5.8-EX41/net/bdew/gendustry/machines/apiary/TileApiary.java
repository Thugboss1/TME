// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

import scala.util.Random$;
import net.bdew.lib.nbt.Type;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.data.DataSlotBoolean$;
import forestry.api.apiculture.IBeeHousing;
import net.bdew.lib.data.DataSlotFloat$;
import net.bdew.lib.data.base.UpdateKind$;
import forestry.api.genetics.AlleleManager;
import net.bdew.gendustry.power.TilePoweredForge;
import net.bdew.gendustry.power.TilePoweredForge$class;
import net.bdew.gendustry.power.TilePoweredTesla;
import net.bdew.gendustry.power.TilePoweredTesla$class;
import net.bdew.lib.tile.inventory.PersistentInventoryTile$class;
import net.minecraft.inventory.IInventory;
import net.bdew.lib.items.ItemUtils$;
import forestry.api.core.EnumHumidity;
import forestry.api.core.BiomeHelper;
import forestry.api.core.EnumTemperature;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.math.Vec3d;
import forestry.api.apiculture.IBeeModifier;
import java.util.Collections;
import forestry.api.apiculture.IBeeListener;
import scala.math.Ordering;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.genetics.IIndividual;
import forestry.api.core.IErrorLogic;
import scala.collection.immutable.IndexedSeq$;
import scala.collection.TraversableLike;
import scala.collection.JavaConversions$;
import net.minecraft.world.biome.Biome;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import net.bdew.gendustry.config.Config$;
import scala.collection.immutable.StringOps;
import scala.runtime.ObjectRef;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;
import forestry.api.genetics.ISpeciesType;
import forestry.api.apiculture.EnumBeeType;
import scala.runtime.IntRef;
import net.bdew.gendustry.api.items.IApiaryUpgrade;
import scala.runtime.NonLocalReturnControl;
import scala.Option$;
import scala.runtime.BoxesRunTime;
import scala.collection.Iterable;
import scala.collection.Seq;
import net.bdew.lib.Misc$;
import scala.collection.IterableLike;
import net.minecraft.util.math.BlockPos;
import net.bdew.lib.data.base.DataSlotContainer;
import net.bdew.lib.data.base.DataSlotContainer$class;
import scala.Enumeration;
import net.minecraft.entity.Entity;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.bdew.lib.data.base.TileDataSlots;
import net.bdew.lib.data.base.TileDataSlots$class;
import net.minecraft.world.World;
import scala.Option;
import scala.Function1;
import net.bdew.lib.capabilities.CapabilityProvider;
import net.bdew.lib.capabilities.CapabilityProvider$class;
import net.minecraft.entity.player.EntityPlayer;
import net.bdew.lib.tile.inventory.InventoryTile;
import net.bdew.lib.tile.inventory.InventoryTile$class;
import net.bdew.lib.tile.inventory.BaseInventory;
import net.bdew.lib.tile.inventory.BaseInventory$class;
import net.minecraft.util.text.ITextComponent;
import net.bdew.lib.tile.inventory.SidedInventory$class;
import net.bdew.lib.block.TileKeepData$class;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.power.TilePoweredBase;
import net.bdew.lib.power.TilePoweredBase$class;
import net.bdew.lib.machine.PoweredMachine;
import net.bdew.gendustry.power.TilePoweredRF;
import net.bdew.gendustry.power.TilePoweredRF$class;
import net.bdew.lib.tile.TileTicking;
import net.bdew.lib.tile.TileTicking$class;
import ic2.api.energy.tile.IEnergyEmitter;
import net.minecraftforge.fml.common.Optional;
import net.bdew.gendustry.power.TilePoweredEU;
import net.bdew.gendustry.power.TilePoweredEU$class;
import net.bdew.gendustry.gui.rscontrol.TileRSControllable$class;
import net.bdew.lib.covers.TileCoverable$class;
import scala.runtime.BoxedUnit;
import scala.Predef$;
import scala.runtime.RichInt$;
import scala.collection.immutable.Range;
import net.bdew.lib.data.base.DataSlot;
import scala.collection.mutable.HashMap;
import scala.PartialFunction;
import net.minecraftforge.common.capabilities.Capability;
import net.bdew.lib.Event0;
import net.bdew.gendustry.gui.rscontrol.DataSlotRSMode;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.minecraft.item.ItemStack;
import net.bdew.lib.data.DataSlotOption;
import net.bdew.lib.data.DataSlotBoolean;
import forestry.api.apiculture.IBeekeepingLogic;
import net.bdew.lib.data.DataSlotFloat;
import net.bdew.lib.data.DataSlotGameProfile;
import net.bdew.gendustry.misc.DataSlotErrorStates;
import net.bdew.lib.power.DataSlotPower;
import forestry.api.apiculture.IBeeRoot;
import net.bdew.gendustry.api.ApiaryModifiers;
import scala.reflect.ScalaSignature;
import forestry.api.apiculture.IBeeHousingInventory;
import net.bdew.gendustry.api.blocks.IIndustrialApiary;
import net.bdew.lib.covers.TileCoverable;
import net.bdew.gendustry.gui.rscontrol.TileRSControllable;
import net.bdew.gendustry.power.TilePowered;
import net.bdew.lib.block.TileKeepData;
import net.bdew.lib.tile.inventory.SidedInventory;
import net.bdew.lib.tile.inventory.PersistentInventoryTile;
import net.bdew.lib.tile.TileExtended;

@ScalaSignature(bytes = "\u0006\u0001\u0011=d\u0001B\u0001\u0003\u00015\u0011!\u0002V5mK\u0006\u0003\u0018.\u0019:z\u0015\t\u0019A!\u0001\u0004ba&\f'/\u001f\u0006\u0003\u000b\u0019\t\u0001\"\\1dQ&tWm\u001d\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u000e\u000191b\u0004J\u0014.gm\n\u0015JU+\u0011\u0005=!R\"\u0001\t\u000b\u0005E\u0011\u0012\u0001\u0002;jY\u0016T!a\u0005\u0005\u0002\u00071L'-\u0003\u0002\u0016!\taA+\u001b7f\u000bb$XM\u001c3fIB\u0011q\u0003H\u0007\u00021)\u0011\u0011DG\u0001\u0005E\u0006\u001cXM\u0003\u0002\u001c%\u0005!A-\u0019;b\u0013\ti\u0002DA\u0007US2,G)\u0019;b'2|Go\u001d\t\u0003?\tj\u0011\u0001\t\u0006\u0003CA\t\u0011\"\u001b8wK:$xN]=\n\u0005\r\u0002#a\u0006)feNL7\u000f^3oi&sg/\u001a8u_JLH+\u001b7f!\tyR%\u0003\u0002'A\tq1+\u001b3fI&sg/\u001a8u_JL\bC\u0001\u0015,\u001b\u0005I#B\u0001\u0016\u0013\u0003\u0015\u0011Gn\\2l\u0013\ta\u0013F\u0001\u0007US2,7*Z3q\t\u0006$\u0018\r\u0005\u0002/c5\tqF\u0003\u00021\r\u0005)\u0001o\\<fe&\u0011!g\f\u0002\f)&dW\rU8xKJ,G\r\u0005\u00025s5\tQG\u0003\u00027o\u0005I!o]2p]R\u0014x\u000e\u001c\u0006\u0003q\u0019\t1aZ;j\u0013\tQTG\u0001\nUS2,'kU\"p]R\u0014x\u000e\u001c7bE2,\u0007C\u0001\u001f@\u001b\u0005i$B\u0001 \u0013\u0003\u0019\u0019wN^3sg&\u0011\u0001)\u0010\u0002\u000e)&dWmQ8wKJ\f'\r\\3\u0011\u0005\t;U\"A\"\u000b\u0005\u0011+\u0015A\u00022m_\u000e\\7O\u0003\u0002G\r\u0005\u0019\u0011\r]5\n\u0005!\u001b%!E%J]\u0012,8\u000f\u001e:jC2\f\u0005/[1ssB\u0011!\nU\u0007\u0002\u0017*\u0011A*T\u0001\u000bCBL7-\u001e7ukJ,'B\u0001$O\u0015\u0005y\u0015\u0001\u00034pe\u0016\u001cHO]=\n\u0005E[%\u0001D%CK\u0016lu\u000eZ5gS\u0016\u0014\bC\u0001&T\u0013\t!6J\u0001\u0007J\u0005\u0016,G*[:uK:,'\u000f\u0005\u0002K-&\u0011qk\u0013\u0002\u0015\u0013\n+W\rS8vg&tw-\u00138wK:$xN]=\t\u000be\u0003A\u0011\u0001.\u0002\rqJg.\u001b;?)\u0005Y\u0006C\u0001/\u0001\u001b\u0005\u0011q!\u00020\u0001\u0011\u0003y\u0016!B:m_R\u001c\bC\u00011b\u001b\u0005\u0001a!\u00022\u0001\u0011\u0003\u0019'!B:m_R\u001c8CA1e!\t)\u0007.D\u0001g\u0015\u00059\u0017!B:dC2\f\u0017BA5g\u0005\u0019\te.\u001f*fM\")\u0011,\u0019C\u0001WR\tq\fC\u0004nC\n\u0007I\u0011\u00018\u0002\u000bE,X-\u001a8\u0016\u0003=\u0004\"!\u001a9\n\u0005E4'aA%oi\"11/\u0019Q\u0001\n=\fa!];fK:\u0004\u0003bB;b\u0005\u0004%\tA\\\u0001\u0006IJ|g.\u001a\u0005\u0007o\u0006\u0004\u000b\u0011B8\u0002\r\u0011\u0014xN\\3!\u0011\u001dI\u0018M1A\u0005\u0002i\fAAY3fgV\t1\u0010E\u0002}\u0003#q1!`A\u0006\u001d\rq\u0018q\u0001\b\u0004\u007f\u0006\u0015QBAA\u0001\u0015\r\t\u0019\u0001D\u0001\u0007yI|w\u000e\u001e \n\u0003\u001dL1!!\u0003g\u0003\u001d\u0001\u0018mY6bO\u0016LA!!\u0004\u0002\u0010\u0005)!+\u00198hK*\u0019\u0011\u0011\u00024\n\t\u0005M\u0011Q\u0003\u0002\n\u0013:\u001cG.^:jm\u0016TA!!\u0004\u0002\u0018)!\u0011\u0011DA\u000e\u0003%IW.\\;uC\ndWMC\u0002\u0002\u001e\u0019\f!bY8mY\u0016\u001cG/[8o\u0011\u001d\t\t#\u0019Q\u0001\nm\fQAY3fg\u0002B\u0001\"!\nb\u0005\u0004%\tA_\u0001\tkB<'/\u00193fg\"9\u0011\u0011F1!\u0002\u0013Y\u0018!C;qOJ\fG-Z:!\u0011!\ti#\u0019b\u0001\n\u0003Q\u0018AB8viB,H\u000fC\u0004\u00022\u0005\u0004\u000b\u0011B>\u0002\u000f=,H\u000f];uA!I\u0011Q\u0007\u0001A\u0002\u0013\u0005\u0011qG\u0001\u0005[>$7/\u0006\u0002\u0002:A!\u00111HA\u001f\u001b\u0005)\u0015bAA \u000b\ny\u0011\t]5beflu\u000eZ5gS\u0016\u00148\u000fC\u0005\u0002D\u0001\u0001\r\u0011\"\u0001\u0002F\u0005AQn\u001c3t?\u0012*\u0017\u000f\u0006\u0003\u0002H\u00055\u0003cA3\u0002J%\u0019\u00111\n4\u0003\tUs\u0017\u000e\u001e\u0005\u000b\u0003\u001f\n\t%!AA\u0002\u0005e\u0012a\u0001=%c!A\u00111\u000b\u0001!B\u0013\tI$A\u0003n_\u0012\u001c\b\u0005C\u0005\u0002X\u0001\u0001\r\u0011\"\u0001\u0002Z\u0005aQn\u001c<f!JLgnY3tgV\u0011\u00111\f\t\u0004K\u0006u\u0013bAA0M\n9!i\\8mK\u0006t\u0007\"CA2\u0001\u0001\u0007I\u0011AA3\u0003AiwN^3Qe&t7-Z:t?\u0012*\u0017\u000f\u0006\u0003\u0002H\u0005\u001d\u0004BCA(\u0003C\n\t\u00111\u0001\u0002\\!A\u00111\u000e\u0001!B\u0013\tY&A\u0007n_Z,\u0007K]5oG\u0016\u001c8\u000f\t\u0005\n\u0003_\u0002!\u0019!C\u0001\u0003c\nqAY3f%>|G/\u0006\u0002\u0002tA\u0019!*!\u001e\n\u0007\u0005]4J\u0001\u0005J\u0005\u0016,'k\\8u\u0011!\tY\b\u0001Q\u0001\n\u0005M\u0014\u0001\u00032fKJ{w\u000e\u001e\u0011\t\u0015\u0005}\u0004\u0001#b\u0001\n\u0003\t\t)A\u0002dM\u001e,\"!a!\u000f\u0007q\u000b))C\u0002\u0002\b\n\tQ\"T1dQ&tW-\u00119jCJL\bBCAF\u0001!\u0005\t\u0015)\u0003\u0002\u0004\u0006!1MZ4!\u0011!\u0001\u0004A1A\u0005\u0002\u0005=UCAAI!\u0011\t\u0019*a&\u000e\u0005\u0005U%B\u0001\u0019\u0013\u0013\u0011\tI*!&\u0003\u001b\u0011\u000bG/Y*m_R\u0004vn^3s\u0011!\ti\n\u0001Q\u0001\n\u0005E\u0015A\u00029po\u0016\u0014\b\u0005C\u0005\u0002\"\u0002\u0011\r\u0011\"\u0001\u0002$\u0006yQM\u001d:pe\u000e{g\u000eZ5uS>t7/\u0006\u0002\u0002&B!\u0011qUAW\u001b\t\tIKC\u0002\u0002,\u001a\tA!\\5tG&!\u0011qVAU\u0005M!\u0015\r^1TY>$XI\u001d:peN#\u0018\r^3t\u0011!\t\u0019\f\u0001Q\u0001\n\u0005\u0015\u0016\u0001E3se>\u00148i\u001c8eSRLwN\\:!\u0011%\t9\f\u0001b\u0001\n\u0003\tI,A\u0003po:,'/\u0006\u0002\u0002<B!\u0011QXA`\u001b\u0005Q\u0012bAAa5\t\u0019B)\u0019;b'2|GoR1nKB\u0013xNZ5mK\"A\u0011Q\u0019\u0001!\u0002\u0013\tY,\u0001\u0004po:,'\u000f\t\u0005\n\u0003\u0013\u0004!\u0019!C\u0001\u0003\u0017\f1bZ;j!J|wM]3tgV\u0011\u0011Q\u001a\t\u0005\u0003{\u000by-C\u0002\u0002Rj\u0011Q\u0002R1uCNcw\u000e\u001e$m_\u0006$\b\u0002CAk\u0001\u0001\u0006I!!4\u0002\u0019\u001d,\u0018\u000e\u0015:pOJ,7o\u001d\u0011\t\u0013\u0005e\u0007A1A\u0005\u0002\u0005m\u0017!\u00027pO&\u001cWCAAo!\rQ\u0015q\\\u0005\u0004\u0003C\\%\u0001E%CK\u0016\\W-\u001a9j]\u001edunZ5d\u0011!\t)\u000f\u0001Q\u0001\n\u0005u\u0017A\u00027pO&\u001c\u0007\u0005C\u0005\u0002j\u0002\u0011\r\u0011\"\u0001\u0002l\u0006A\u0001.Y:MS\u001eDG/\u0006\u0002\u0002nB!\u0011QXAx\u0013\r\t\tP\u0007\u0002\u0010\t\u0006$\u0018m\u00157pi\n{w\u000e\\3b]\"A\u0011Q\u001f\u0001!\u0002\u0013\ti/A\u0005iCNd\u0015n\u001a5uA!AQ\u000e\u0001b\u0001\n\u0003\tI0\u0006\u0002\u0002|B1\u0011QXA\u007f\u0005\u0003I1!a@\u001b\u00059!\u0015\r^1TY>$x\n\u001d;j_:\u0004BAa\u0001\u0003\u000e5\u0011!Q\u0001\u0006\u0005\u0005\u000f\u0011I!\u0001\u0003ji\u0016l'b\u0001B\u0006\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0005\u0005\u001f\u0011)AA\u0005Ji\u0016l7\u000b^1dW\"91\u000f\u0001Q\u0001\n\u0005m\bb\u0002B\u000b\u0001\u0011\u0005!qC\u0001\u0010kB$\u0017\r^3N_\u0012Lg-[3sgR\u0011\u0011q\t\u0005\b\u00057\u0001A\u0011\tB\u000f\u0003a\u0019X\r^%om\u0016tGo\u001c:z'2|GoQ8oi\u0016tGo\u001d\u000b\u0007\u0003\u000f\u0012yBa\t\t\u000f\t\u0005\"\u0011\u0004a\u0001_\u0006!1\u000f\\8u\u0011!\u0011)C!\u0007A\u0002\t\u0005\u0011!B:uC\u000e\\\u0007b\u0002B\u0015\u0001\u0011\u0005#qC\u0001\n[\u0006\u00148\u000eR5sifDqA!\f\u0001\t\u0003\u00119\"\u0001\be_6{g/\u001a)sS:\u001cWm]:\t\u0011\tE\u0002\u00011A\u0005\u00029\f\u0011\u0002^5dW\u000e{WO\u001c;\t\u0013\tU\u0002\u00011A\u0005\u0002\t]\u0012!\u0004;jG.\u001cu.\u001e8u?\u0012*\u0017\u000f\u0006\u0003\u0002H\te\u0002\"CA(\u0005g\t\t\u00111\u0001p\u0011\u001d\u0011i\u0004\u0001Q!\n=\f!\u0002^5dW\u000e{WO\u001c;!\u0011\u001d\u0011\t\u0005\u0001C\u0001\u0005\u0007\n!bZ3u+B<'/\u00193f)\u0011\u0011)E!\u0015\u0011\t\t\u001d#QJ\u0007\u0003\u0005\u0013R1Aa\u0013F\u0003\u0015IG/Z7t\u0013\u0011\u0011yE!\u0013\u0003\u001d%\u000b\u0005/[1ssV\u0003xM]1eK\"A!Q\u0005B \u0001\u0004\u0011\t\u0001C\u0004\u0003V\u0001!\tAa\u0016\u0002\u0013%\u001cX\u000b]4sC\u0012,G\u0003BA.\u00053B\u0001B!\n\u0003T\u0001\u0007!\u0011\u0001\u0005\b\u0005;\u0002A\u0011\u0001B0\u0003a9W\r^'bq\u0006#G-\u001b;j_:\fG.\u00169he\u0006$Wm\u001d\u000b\u0004_\n\u0005\u0004\u0002\u0003B\u0013\u00057\u0002\rA!\u0001\t\u000f\t\u0015\u0004\u0001\"\u0011\u0003h\u0005\u0011\u0012n]%uK64\u0016\r\\5e\r>\u00148\u000b\\8u)\u0019\tYF!\u001b\u0003l!9!\u0011\u0005B2\u0001\u0004y\u0007\u0002\u0003B\u0013\u0005G\u0002\rA!\u0001\t\u000f\t=\u0004\u0001\"\u0001\u0003r\u0005Aq-\u001a;Ti\u0006$8/\u0006\u0002\u0003tA)QP!\u001e\u0003z%!!qOA\b\u0005\u0011a\u0015n\u001d;\u0011\t\tm$\u0011\u0011\b\u0004K\nu\u0014b\u0001B@M\u00061\u0001K]3eK\u001aLAAa!\u0003\u0006\n11\u000b\u001e:j]\u001eT1Aa g\u0011\u001d\u0011I\t\u0001C\u0001\u0005\u0017\u000b\u0001bZ3u\u0005&|W.\u001a\u000b\u0003\u0005\u001b\u0003BAa$\u0003\u001a6\u0011!\u0011\u0013\u0006\u0005\u0005'\u0013)*A\u0003cS>lWM\u0003\u0003\u0003\u0018\n%\u0011!B<pe2$\u0017\u0002\u0002BN\u0005#\u0013QAQ5p[\u0016DqAa(\u0001\t\u0003\u0012\t+\u0001\thKR\u001c\u0016N_3J]Z,g\u000e^8ssR\tq\u000eC\u0004\u0003&\u0002!\tAa*\u0002!\u001d,G/T8eS\u001aLW\r\u001a\"j_6,WC\u0001BG\u0011\u001d\u0011Y\u000b\u0001C!\u0005[\u000bQbY1o\u0013:\u001cXM\u001d;Ji\u0016lG\u0003CA.\u0005_\u0013\tLa-\t\u000f\t\u0005\"\u0011\u0016a\u0001_\"A!Q\u0005BU\u0001\u0004\u0011\t\u0001\u0003\u0005\u00036\n%\u0006\u0019\u0001B\\\u0003\u0011\u0019\u0018\u000eZ3\u0011\t\te&qX\u0007\u0003\u0005wSAA!0\u0003\n\u0005!Q\u000f^5m\u0013\u0011\u0011\tMa/\u0003\u0015\u0015sW/\u001c$bG&tw\rC\u0004\u0003F\u0002!\tEa2\u0002\u001d\r\fg.\u0012=ue\u0006\u001cG/\u0013;f[RA\u00111\fBe\u0005\u0017\u0014i\rC\u0004\u0003\"\t\r\u0007\u0019A8\t\u0011\t\u0015\"1\u0019a\u0001\u0005\u0003A\u0001B!.\u0003D\u0002\u0007!q\u0017\u0005\b\u0005#\u0004A\u0011\tBj\u0003-9W\r^+qOJ\fG-Z:\u0015\u0005\tU\u0007C\u0002Bl\u0005?\u0014\t!\u0004\u0002\u0003Z*!!Q\u0018Bn\u0015\t\u0011i.\u0001\u0003kCZ\f\u0017\u0002\u0002B<\u00053DqAa9\u0001\t\u0003\u0012)/\u0001\u0007hKRlu\u000eZ5gS\u0016\u00148\u000f\u0006\u0002\u0002:!9!\u0011\u001e\u0001\u0005B\t-\u0018!D4fi\u0016\u0013(o\u001c:M_\u001eL7\r\u0006\u0002\u0003nB!!q\u001eB{\u001b\t\u0011\tPC\u0002\u0003t6\u000bAaY8sK&!!q\u001fBy\u0005-IUI\u001d:pe2{w-[2\t\u000f\tm\b\u0001\"\u0011\u0003\u0018\u0005aqN\\)vK\u0016tG)Z1uQ\"9!q \u0001\u0005B\r\u0005\u0011\u0001E<fCJ|U\u000f^#rk&\u0004X.\u001a8u)\u0011\t9ea\u0001\t\u000f\r\u0015!Q a\u0001_\u00061\u0011-\\8v]RDqa!\u0003\u0001\t\u0003\u001aY!A\tp]B{G\u000e\\3o%\u0016$(/[3wK\u0012$B!a\u0017\u0004\u000e!A1qBB\u0004\u0001\u0004\u0019\t\"\u0001\u0004q_2dWM\u001c\t\u0005\u0007'\u0019I\"\u0004\u0002\u0004\u0016)\u00191qC'\u0002\u0011\u001d,g.\u001a;jGNLAaa\u0007\u0004\u0016\tY\u0011*\u00138eSZLG-^1m\u0011\u001d\u0019y\u0002\u0001C!\u0007C\tAcZ3u)\u0016\u0014(/\u001b;peflu\u000eZ5gS\u0016\u0014HCBB\u0012\u0007S\u0019\u0019\u0004E\u0002f\u0007KI1aa\ng\u0005\u00151En\\1u\u0011!\u0019Yc!\bA\u0002\r5\u0012AB4f]>lW\rE\u0002K\u0007_I1a!\rL\u0005)I%)Z3HK:|W.\u001a\u0005\t\u0007k\u0019i\u00021\u0001\u0004$\u0005y1-\u001e:sK:$Xj\u001c3jM&,'\u000fC\u0004\u0004:\u0001!\tea\u000f\u0002'\u001d,G/T;uCRLwN\\'pI&4\u0017.\u001a:\u0015\u0011\r\r2QHB \u0007\u0007B\u0001ba\u000b\u00048\u0001\u00071Q\u0006\u0005\t\u0007\u0003\u001a9\u00041\u0001\u0004.\u0005!Q.\u0019;f\u0011!\u0019)da\u000eA\u0002\r\r\u0002bBB$\u0001\u0011\u00053\u0011J\u0001\u0014O\u0016$H*\u001b4fgB\fg.T8eS\u001aLWM\u001d\u000b\t\u0007G\u0019Ye!\u0014\u0004P!A11FB#\u0001\u0004\u0019i\u0003\u0003\u0005\u0004B\r\u0015\u0003\u0019AB\u0017\u0011!\u0019)d!\u0012A\u0002\r\r\u0002bBB*\u0001\u0011\u00053QK\u0001\u0016O\u0016$\bK]8ek\u000e$\u0018n\u001c8N_\u0012Lg-[3s)\u0019\u0019\u0019ca\u0016\u0004Z!A11FB)\u0001\u0004\u0019i\u0003\u0003\u0005\u00046\rE\u0003\u0019AB\u0012\u0011\u001d\u0019i\u0006\u0001C!\u0007?\nAcZ3u\r2|w/\u001a:j]\u001elu\u000eZ5gS\u0016\u0014HCBB\u0012\u0007C\u001a\u0019\u0007\u0003\u0005\u0004,\rm\u0003\u0019AB\u0017\u0011!\u0019)da\u0017A\u0002\r\r\u0002bBB4\u0001\u0011\u00053\u0011N\u0001\u0010O\u0016$x)\u001a8fi&\u001cG)Z2bsR111EB6\u0007[B\u0001ba\u000b\u0004f\u0001\u00071Q\u0006\u0005\t\u0007k\u0019)\u00071\u0001\u0004$!91\u0011\u000f\u0001\u0005B\rM\u0014\u0001C5t'\u0016\fG.\u001a3\u0015\u0005\u0005m\u0003bBB<\u0001\u0011\u000531O\u0001\u000eSN\u001cV\r\u001c4MS\u001eDG/\u001a3\t\u000f\rm\u0004\u0001\"\u0011\u0004t\u0005\u0019\u0012n]*v]2Lw\r\u001b;TS6,H.\u0019;fI\"91q\u0010\u0001\u0005B\rM\u0014!C5t\u0011\u0016dG.[:i\u0011\u001d\u0019\u0019\t\u0001C!\u0007\u000b\u000b\u0001bZ3u/>\u0014H\u000e\u001a\u000b\u0003\u0007\u000f\u0003Ba!#\u0004\f6\u0011!QS\u0005\u0005\u0007\u001b\u0013)JA\u0003X_JdG\rC\u0004\u0004\u0012\u0002!\tea%\u0002\u001d\u001d,GoQ8pe\u0012Lg.\u0019;fgR\u00111Q\u0013\t\u0005\u0007/\u001bi*\u0004\u0002\u0004\u001a*!11\u0014B^\u0003\u0011i\u0017\r\u001e5\n\t\r}5\u0011\u0014\u0002\t\u00052|7m\u001b)pg\"911\u0015\u0001\u0005B\r\u0015\u0015aC4fi^{'\u000f\u001c3PE*Dqaa*\u0001\t\u0003\u001aI+A\bhKR\u0014U-Z%om\u0016tGo\u001c:z)\u0005)\u0006bBBW\u0001\u0011\u00053qV\u0001\u0010O\u0016$()Z3MSN$XM\\3sgR\u00111\u0011\u0017\t\u0006\u0007g\u001bILU\u0007\u0003\u0007kSAaa.\u0003\\\u0006!A.\u00198h\u0013\u0011\u0019Yl!.\u0003\u0011%#XM]1cY\u0016Dqaa0\u0001\t\u0003\u001a\t-A\bhKR\u0014U-Z'pI&4\u0017.\u001a:t)\t\u0019\u0019\rE\u0003\u00044\u000ee\u0016\nC\u0004\u0004H\u0002!\te!3\u0002%\u001d,GOQ3fW\u0016,\u0007/\u001b8h\u0019><\u0017n\u0019\u000b\u0003\u0003;Dqa!4\u0001\t\u0003\u001ay-A\nhKR\u0014U-\u001a$Y\u0007>|'\u000fZ5oCR,7\u000f\u0006\u0002\u0004RB!1qSBj\u0013\u0011\u0019)n!'\u0003\u000bY+7m\r3\t\u000f\re\u0007\u0001\"\u0011\u0003\"\u0006\u0011r-\u001a;CY>\u001c7\u000eT5hQR4\u0016\r\\;f\u0011\u001d\u0019i\u000e\u0001C!\u0007g\n\u0011cY1o\u00052|7m[*fKRCWmU6z\u0011\u001d\u0019\t\u000f\u0001C!\u0007G\f\u0001bZ3u\u001f^tWM\u001d\u000b\u0003\u0007K\u0004Baa:\u0004v6\u00111\u0011\u001e\u0006\u0005\u0007W\u001ci/A\u0004bkRDG.\u001b2\u000b\t\r=8\u0011_\u0001\u0007[>T\u0017M\\4\u000b\u0005\rM\u0018aA2p[&!1q_Bu\u0005-9\u0015-\\3Qe>4\u0017\u000e\\3\t\u000f\rm\b\u0001\"\u0011\u0004~\u0006qq-\u001a;UK6\u0004XM]1ukJ,GCAB\u0000!\u0011\u0011y\u000f\"\u0001\n\t\u0011\r!\u0011\u001f\u0002\u0010\u000b:,X\u000eV3na\u0016\u0014\u0018\r^;sK\"9Aq\u0001\u0001\u0005B\u0011%\u0011aC4fi\"+X.\u001b3jif$\"\u0001b\u0003\u0011\t\t=HQB\u0005\u0005\t\u001f\u0011\tP\u0001\u0007F]Vl\u0007*^7jI&$\u0018\u0010C\u0004\u0005\u0014\u0001!\tea\u001d\u0002\u0013%\u001c(+Y5oS:<\u0007b\u0002C\f\u0001\u0011\u0005C\u0011D\u0001\tg\u0016$\u0018+^3f]R!\u0011q\tC\u000e\u0011!\u0011)\u0003\"\u0006A\u0002\t\u0005\u0001b\u0002C\u0010\u0001\u0011\u0005C\u0011E\u0001\tg\u0016$HI]8oKR!\u0011q\tC\u0012\u0011!\u0011)\u0003\"\bA\u0002\t\u0005\u0001b\u0002C\u0014\u0001\u0011\u0005C\u0011F\u0001\tO\u0016$\u0018+^3f]R\u0011!\u0011\u0001\u0005\b\t[\u0001A\u0011\tC\u0015\u0003!9W\r\u001e#s_:,\u0007b\u0002C\u0019\u0001\u0011\u0005C1G\u0001\u000bC\u0012$\u0007K]8ek\u000e$HCBA.\tk!I\u0004\u0003\u0005\u00058\u0011=\u0002\u0019\u0001B\u0001\u0003\u001d\u0001(o\u001c3vGRD\u0001\u0002b\u000f\u00050\u0001\u0007\u00111L\u0001\u0004C2d\u0007b\u0002C \u0001\u0011\u0005C\u0011I\u0001\rSN4\u0016\r\\5e\u0007>4XM\u001d\u000b\u0007\u00037\"\u0019\u0005\"\u0012\t\u0011\tUFQ\ba\u0001\u0005oC\u0001\u0002b\u0012\u0005>\u0001\u0007!\u0011A\u0001\u0006G>4XM\u001d\u0005\b\t\u0017\u0002A\u0011\tC'\u0003I\tg\r^3s)&dWM\u0011:fC.\u001c\u0016M^3\u0015\t\u0011=C1\f\t\u0005\t#\"9&\u0004\u0002\u0005T)!AQ\u000bB\u0005\u0003\rq'\r^\u0005\u0005\t3\"\u0019F\u0001\bO\u0005R#\u0016mZ\"p[B|WO\u001c3\t\u0011\u0011uC\u0011\na\u0001\t\u001f\n\u0011\u0001\u001e\u0005\r\tC\u0002\u0001\u0013!A\u0001\u0002\u0013\u0005A1M\u0001\u0010aJ|G/Z2uK\u0012$so\u001c:mIR!1q\u0011C3\u0011%\ty\u0005b\u0018\u0002\u0002\u0003\u00071\f\u0003\u0007\u0005j\u0001\u0001\n\u0011!A\u0001\n\u0003!Y'A\u0007qe>$Xm\u0019;fI\u0012\u0002xn\u001d\u000b\u0005\u0007+#i\u0007C\u0005\u0002P\u0011\u001d\u0014\u0011!a\u00017\u0002")
public class TileApiary extends TileExtended implements PersistentInventoryTile, SidedInventory, TileKeepData, TilePowered, TileRSControllable, TileCoverable, IIndustrialApiary, IBeeHousingInventory
{
    private ApiaryModifiers mods;
    private boolean movePrincess;
    private final IBeeRoot beeRoot;
    private MachineApiary$ cfg;
    private final DataSlotPower power;
    private final DataSlotErrorStates errorConditions;
    private final DataSlotGameProfile owner;
    private final DataSlotFloat guiProgress;
    private final IBeekeepingLogic logic;
    private final DataSlotBoolean hasLight;
    private final DataSlotOption<ItemStack> queen;
    private int tickCount;
    private volatile TileApiary$slots$ slots$module;
    private final Map<EnumFacing, DataSlotOption<ItemStack>> covers;
    private final DataSlotRSMode rsmode;
    private boolean sentLoaded;
    private final float net$bdew$gendustry$power$TilePoweredEU$$ratio;
    private final int sinkTier;
    private final Event0 clientTick;
    private final Event0 serverTick;
    private final float net$bdew$gendustry$power$TilePoweredRF$$ratio;
    private boolean allowSided;
    private ItemStack[] inv;
    private Map<Capability<?>, PartialFunction<EnumFacing, ?>> caps;
    private final HashMap<String, DataSlot> dataSlots;
    private long lastChange;
    private long lastGuiPacket;
    private volatile byte bitmap$0;
    
    private TileApiary$slots$ slots$lzycompute() {
        synchronized (this) {
            if (this.slots$module == null) {
                this.slots$module = new Object(this) {
                    private final int queen = 0;
                    private final int drone = 1;
                    private final Range.Inclusive bees = RichInt$.MODULE$.to$extension0(Predef$.MODULE$.intWrapper(0), 1);
                    private final Range.Inclusive upgrades = RichInt$.MODULE$.to$extension0(Predef$.MODULE$.intWrapper(2), 5);
                    private final Range.Inclusive output = RichInt$.MODULE$.to$extension0(Predef$.MODULE$.intWrapper(6), 14);
                    
                    public int queen() {
                        return this.queen;
                    }
                    
                    public int drone() {
                        return this.drone;
                    }
                    
                    public Range.Inclusive bees() {
                        return this.bees;
                    }
                    
                    public Range.Inclusive upgrades() {
                        return this.upgrades;
                    }
                    
                    public Range.Inclusive output() {
                        return this.output;
                    }
                };
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.slots$module;
        }
    }
    
    private MachineApiary$ cfg$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.cfg = MachineApiary$.MODULE$;
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.cfg;
        }
    }
    
    public Map<EnumFacing, DataSlotOption<ItemStack>> covers() {
        return this.covers;
    }
    
    public void net$bdew$lib$covers$TileCoverable$_setter_$covers_$eq(final Map x$1) {
        this.covers = (Map<EnumFacing, DataSlotOption<ItemStack>>)x$1;
    }
    
    public void onCoversChanged() {
        TileCoverable$class.onCoversChanged((TileCoverable)this);
    }
    
    public void tickCovers() {
        TileCoverable$class.tickCovers((TileCoverable)this);
    }
    
    public DataSlotRSMode rsmode() {
        return this.rsmode;
    }
    
    public void net$bdew$gendustry$gui$rscontrol$TileRSControllable$_setter_$rsmode_$eq(final DataSlotRSMode x$1) {
        this.rsmode = x$1;
    }
    
    public boolean canWork() {
        return TileRSControllable$class.canWork(this);
    }
    
    public boolean sentLoaded() {
        return this.sentLoaded;
    }
    
    public void sentLoaded_$eq(final boolean x$1) {
        this.sentLoaded = x$1;
    }
    
    private float net$bdew$gendustry$power$TilePoweredEU$$ratio$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.net$bdew$gendustry$power$TilePoweredEU$$ratio = TilePoweredEU$class.net$bdew$gendustry$power$TilePoweredEU$$ratio(this);
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.net$bdew$gendustry$power$TilePoweredEU$$ratio;
        }
    }
    
    public float net$bdew$gendustry$power$TilePoweredEU$$ratio() {
        return ((byte)(this.bitmap$0 & 0x2) == 0) ? this.net$bdew$gendustry$power$TilePoweredEU$$ratio$lzycompute() : this.net$bdew$gendustry$power$TilePoweredEU$$ratio;
    }
    
    private int sinkTier$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x4) == 0) {
                this.sinkTier = TilePoweredEU$class.sinkTier(this);
                this.bitmap$0 |= 0x4;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.sinkTier;
        }
    }
    
    public int sinkTier() {
        return ((byte)(this.bitmap$0 & 0x4) == 0) ? this.sinkTier$lzycompute() : this.sinkTier;
    }
    
    public void func_145843_s() {
        TilePoweredEU$class.invalidate(this);
    }
    
    public void onChunkUnload() {
        TilePoweredEU$class.onChunkUnload(this);
    }
    
    @Optional.Method(modid = "ic2")
    public void sendUnload() {
        TilePoweredEU$class.sendUnload(this);
    }
    
    @Optional.Method(modid = "ic2")
    public void sendLoad() {
        TilePoweredEU$class.sendLoad(this);
    }
    
    public double getDemandedEnergy() {
        return TilePoweredEU$class.getDemandedEnergy(this);
    }
    
    public int getSinkTier() {
        return TilePoweredEU$class.getSinkTier(this);
    }
    
    public double injectEnergy(final EnumFacing directionFrom, final double amount, final double p3) {
        return TilePoweredEU$class.injectEnergy(this, directionFrom, amount, p3);
    }
    
    public boolean acceptsEnergyFrom(final IEnergyEmitter iEnergyEmitter, final EnumFacing enumFacing) {
        return TilePoweredEU$class.acceptsEnergyFrom(this, iEnergyEmitter, enumFacing);
    }
    
    public Event0 clientTick() {
        return this.clientTick;
    }
    
    public Event0 serverTick() {
        return this.serverTick;
    }
    
    public void net$bdew$lib$tile$TileTicking$_setter_$clientTick_$eq(final Event0 x$1) {
        this.clientTick = x$1;
    }
    
    public void net$bdew$lib$tile$TileTicking$_setter_$serverTick_$eq(final Event0 x$1) {
        this.serverTick = x$1;
    }
    
    public final void func_73660_a() {
        TileTicking$class.update((TileTicking)this);
    }
    
    private float net$bdew$gendustry$power$TilePoweredRF$$ratio$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x8) == 0) {
                this.net$bdew$gendustry$power$TilePoweredRF$$ratio = TilePoweredRF$class.net$bdew$gendustry$power$TilePoweredRF$$ratio(this);
                this.bitmap$0 |= 0x8;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.net$bdew$gendustry$power$TilePoweredRF$$ratio;
        }
    }
    
    public float net$bdew$gendustry$power$TilePoweredRF$$ratio() {
        return ((byte)(this.bitmap$0 & 0x8) == 0) ? this.net$bdew$gendustry$power$TilePoweredRF$$ratio$lzycompute() : this.net$bdew$gendustry$power$TilePoweredRF$$ratio;
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return TilePoweredRF$class.receiveEnergy(this, from, maxReceive, simulate);
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return TilePoweredRF$class.canConnectEnergy(this, from);
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return TilePoweredRF$class.getEnergyStored(this, from);
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return TilePoweredRF$class.getMaxEnergyStored(this, from);
    }
    
    public void configurePower(final PoweredMachine cfg) {
        TilePoweredBase$class.configurePower((TilePoweredBase)this, cfg);
    }
    
    public NBTTagCompound beforeTileBreakLoad(final NBTTagCompound t) {
        return TileKeepData$class.beforeTileBreakLoad((TileKeepData)this, t);
    }
    
    public final void saveToItem(final ItemStack is) {
        TileKeepData$class.saveToItem((TileKeepData)this, is);
    }
    
    public final void loadFromItem(final ItemStack is) {
        TileKeepData$class.loadFromItem((TileKeepData)this, is);
    }
    
    public boolean allowSided() {
        return this.allowSided;
    }
    
    public void allowSided_$eq(final boolean x$1) {
        this.allowSided = x$1;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return SidedInventory$class.getSlotsForFace((SidedInventory)this, side);
    }
    
    public ITextComponent func_145748_c_() {
        return InventoryTile$class.getDisplayName((InventoryTile)this);
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return InventoryTile$class.isUsableByPlayer((InventoryTile)this, player);
    }
    
    public ItemStack[] inv() {
        return this.inv;
    }
    
    public void inv_$eq(final ItemStack[] x$1) {
        this.inv = x$1;
    }
    
    public int func_70297_j_() {
        return BaseInventory$class.getInventoryStackLimit((BaseInventory)this);
    }
    
    public boolean func_145818_k_() {
        return BaseInventory$class.hasCustomName((BaseInventory)this);
    }
    
    public String func_70005_c_() {
        return BaseInventory$class.getName((BaseInventory)this);
    }
    
    public void func_174886_c(final EntityPlayer player) {
        BaseInventory$class.closeInventory((BaseInventory)this, player);
    }
    
    public void func_174889_b(final EntityPlayer player) {
        BaseInventory$class.openInventory((BaseInventory)this, player);
    }
    
    public boolean func_191420_l() {
        return BaseInventory$class.isEmpty((BaseInventory)this);
    }
    
    public ItemStack func_70301_a(final int i) {
        return BaseInventory$class.getStackInSlot((BaseInventory)this, i);
    }
    
    public ItemStack func_70304_b(final int slot) {
        return BaseInventory$class.removeStackFromSlot((BaseInventory)this, slot);
    }
    
    public ItemStack func_70298_a(final int slot, final int n) {
        return BaseInventory$class.decrStackSize((BaseInventory)this, slot, n);
    }
    
    public void func_174888_l() {
        BaseInventory$class.clear((BaseInventory)this);
    }
    
    public int func_174890_g() {
        return BaseInventory$class.getFieldCount((BaseInventory)this);
    }
    
    public int func_174887_a_(final int id) {
        return BaseInventory$class.getField((BaseInventory)this, id);
    }
    
    public void func_174885_b(final int id, final int value) {
        BaseInventory$class.setField((BaseInventory)this, id, value);
    }
    
    public Map<Capability<?>, PartialFunction<EnumFacing, ?>> caps() {
        return this.caps;
    }
    
    public void caps_$eq(final Map<Capability<?>, PartialFunction<EnumFacing, ?>> x$1) {
        this.caps = x$1;
    }
    
    public <T> void addCapability(final Capability<T> cap, final PartialFunction<EnumFacing, T> f) {
        CapabilityProvider$class.addCapability((CapabilityProvider)this, (Capability)cap, (PartialFunction)f);
    }
    
    public <T> void addCapability(final Capability<T> cap, final T handler) {
        CapabilityProvider$class.addCapability((CapabilityProvider)this, (Capability)cap, (Object)handler);
    }
    
    public <T> void addCapabilityOption(final Capability<T> cap, final Function1<EnumFacing, Option<T>> f) {
        CapabilityProvider$class.addCapabilityOption((CapabilityProvider)this, (Capability)cap, (Function1)f);
    }
    
    public <T> void addCachedSidedCapability(final Capability<T> cap, final Function1<EnumFacing, T> factory) {
        CapabilityProvider$class.addCachedSidedCapability((CapabilityProvider)this, (Capability)cap, (Function1)factory);
    }
    
    public final <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        return (T)CapabilityProvider$class.getCapability((CapabilityProvider)this, (Capability)capability, facing);
    }
    
    public final boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return CapabilityProvider$class.hasCapability((CapabilityProvider)this, (Capability)capability, facing);
    }
    
    public World getWorldObject() {
        return TileDataSlots$class.getWorldObject((TileDataSlots)this);
    }
    
    public void dataSlotChanged(final DataSlot slot) {
        TileDataSlots$class.dataSlotChanged((TileDataSlots)this, slot);
    }
    
    public SPacketUpdateTileEntity getDataSlotPacket() {
        return TileDataSlots$class.getDataSlotPacket((TileDataSlots)this);
    }
    
    public void extDataPacket(final int id, final NBTTagCompound data) {
        TileDataSlots$class.extDataPacket((TileDataSlots)this, id, data);
    }
    
    public boolean isEntityInRange(final Entity entity, final double range) {
        return TileDataSlots$class.isEntityInRange((TileDataSlots)this, entity, range);
    }
    
    public HashMap<String, DataSlot> dataSlots() {
        return this.dataSlots;
    }
    
    public long lastChange() {
        return this.lastChange;
    }
    
    public void lastChange_$eq(final long x$1) {
        this.lastChange = x$1;
    }
    
    public long lastGuiPacket() {
        return this.lastGuiPacket;
    }
    
    public void lastGuiPacket_$eq(final long x$1) {
        this.lastGuiPacket = x$1;
    }
    
    public final boolean TRACE() {
        return false;
    }
    
    public void net$bdew$lib$data$base$DataSlotContainer$_setter_$dataSlots_$eq(final HashMap x$1) {
        this.dataSlots = (HashMap<String, DataSlot>)x$1;
    }
    
    public void doSave(final Enumeration.Value kind, final NBTTagCompound t) {
        DataSlotContainer$class.doSave((DataSlotContainer)this, kind, t);
    }
    
    public void doLoad(final Enumeration.Value kind, final NBTTagCompound t) {
        DataSlotContainer$class.doLoad((DataSlotContainer)this, kind, t);
    }
    
    public TileApiary$slots$ slots() {
        return (this.slots$module == null) ? this.slots$lzycompute() : this.slots$module;
    }
    
    public ApiaryModifiers mods() {
        return this.mods;
    }
    
    public void mods_$eq(final ApiaryModifiers x$1) {
        this.mods = x$1;
    }
    
    public boolean movePrincess() {
        return this.movePrincess;
    }
    
    public void movePrincess_$eq(final boolean x$1) {
        this.movePrincess = x$1;
    }
    
    public IBeeRoot beeRoot() {
        return this.beeRoot;
    }
    
    public MachineApiary$ cfg() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.cfg$lzycompute() : this.cfg;
    }
    
    public DataSlotPower power() {
        return this.power;
    }
    
    public DataSlotErrorStates errorConditions() {
        return this.errorConditions;
    }
    
    public DataSlotGameProfile owner() {
        return this.owner;
    }
    
    public DataSlotFloat guiProgress() {
        return this.guiProgress;
    }
    
    public IBeekeepingLogic logic() {
        return this.logic;
    }
    
    public DataSlotBoolean hasLight() {
        return this.hasLight;
    }
    
    public DataSlotOption<ItemStack> queen() {
        return this.queen;
    }
    
    public void updateModifiers() {
        this.mods_$eq(new ApiaryModifiers());
        ((IterableLike)Misc$.MODULE$.iterSome((Seq)Predef$.MODULE$.wrapRefArray((Object[])this.inv()), (Iterable)this.slots().upgrades()).filter((Function1)new TileApiary$$anonfun$updateModifiers.TileApiary$$anonfun$updateModifiers$1(this))).foreach((Function1)new TileApiary$$anonfun$updateModifiers.TileApiary$$anonfun$updateModifiers$2(this));
        this.hasLight().$colon$eq((Object)BoxesRunTime.boxToBoolean(this.mods().isSelfLighted));
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        if (slot == this.slots().queen()) {
            this.queen().$colon$eq(Option$.MODULE$.apply((Object)stack));
        }
        BaseInventory$class.setInventorySlotContents((BaseInventory)this, slot, stack);
    }
    
    public void func_70296_d() {
        this.updateModifiers();
        super.func_70296_d();
    }
    
    public void doMovePrincess() {
        final Object o = new Object();
        try {
            Misc$.MODULE$.iterSomeEnum((Seq)Predef$.MODULE$.wrapRefArray((Object[])this.inv()), (Iterable)this.slots().output()).withFilter((Function1)new TileApiary$$anonfun$doMovePrincess.TileApiary$$anonfun$doMovePrincess$1(this)).withFilter((Function1)new TileApiary$$anonfun$doMovePrincess.TileApiary$$anonfun$doMovePrincess$2(this)).foreach((Function1)new TileApiary$$anonfun$doMovePrincess.TileApiary$$anonfun$doMovePrincess$3(this, o));
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() != o) {
                throw nonLocalReturnControl;
            }
            nonLocalReturnControl.value$mcV$sp();
        }
    }
    
    public int tickCount() {
        return this.tickCount;
    }
    
    public void tickCount_$eq(final int x$1) {
        this.tickCount = x$1;
    }
    
    public IApiaryUpgrade getUpgrade(final ItemStack stack) {
        return (IApiaryUpgrade)stack.func_77973_b();
    }
    
    public boolean isUpgrade(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() instanceof IApiaryUpgrade;
    }
    
    public int getMaxAdditionalUpgrades(final ItemStack stack) {
        if (this.isUpgrade(stack)) {
            final IntRef existing = IntRef.create(0);
            final long thisId = this.getUpgrade(stack).getStackingId(stack);
            ((IterableLike)Misc$.MODULE$.iterSome((Seq)Predef$.MODULE$.wrapRefArray((Object[])this.inv()), (Iterable)this.slots().upgrades()).filter((Function1)new TileApiary$$anonfun$getMaxAdditionalUpgrades.TileApiary$$anonfun$getMaxAdditionalUpgrades$1(this))).foreach((Function1)new TileApiary$$anonfun$getMaxAdditionalUpgrades.TileApiary$$anonfun$getMaxAdditionalUpgrades$2(this, existing, thisId));
            return this.getUpgrade(stack).getMaxNumber(stack) - existing.elem;
        }
        return 0;
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return !stack.func_190926_b() && (this.slots().upgrades().contains(slot) ? (this.getMaxAdditionalUpgrades(stack) >= stack.func_190916_E()) : ((slot == this.slots().queen()) ? (this.beeRoot().isMember(stack, (ISpeciesType)EnumBeeType.QUEEN) || this.beeRoot().isMember(stack, (ISpeciesType)EnumBeeType.PRINCESS)) : (slot == this.slots().drone() && this.beeRoot().isMember(stack, (ISpeciesType)EnumBeeType.DRONE))));
    }
    
    public List<String> getStats() {
        final ObjectRef strings = ObjectRef.create((Object)List$.MODULE$.empty());
        strings.elem = ((List)strings.elem).$colon$plus((Object)Misc$.MODULE$.toLocalF("gendustry.label.energy", (Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { new StringOps(Predef$.MODULE$.augmentString("%.1f")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToFloat(this.cfg().baseMjPerTick() * this.mods().energy * Config$.MODULE$.powerShowMultiplier()) })), Config$.MODULE$.powerShowUnits() })), List$.MODULE$.canBuildFrom());
        strings.elem = ((List)strings.elem).$colon$plus((Object)Misc$.MODULE$.toLocalF("gendustry.label.temperature", (Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.toLocal(this.getTemperature().getName()) })), List$.MODULE$.canBuildFrom());
        strings.elem = ((List)strings.elem).$colon$plus((Object)Misc$.MODULE$.toLocalF("gendustry.label.humidity", (Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.toLocal(this.getHumidity().getName()) })), List$.MODULE$.canBuildFrom());
        ((Option)DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.queen())).foreach((Function1)new TileApiary$$anonfun$getStats.TileApiary$$anonfun$getStats$1(this, strings));
        return (List<String>)strings.elem;
    }
    
    public Biome getBiome() {
        return this.field_145850_b.func_180494_b(this.field_174879_c);
    }
    
    public int func_70302_i_() {
        return 15;
    }
    
    public Biome getModifiedBiome() {
        return (this.mods().biomeOverride == null) ? this.getBiome() : this.mods().biomeOverride;
    }
    
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing side) {
        return this.slots().bees().contains(slot) && this.func_94041_b(slot, stack);
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        return this.slots().output().contains(slot);
    }
    
    public java.util.List<ItemStack> getUpgrades() {
        return JavaConversions$.MODULE$.seqAsJavaList((Seq)((TraversableLike)this.slots().upgrades().map((Function1)Predef$.MODULE$.wrapRefArray((Object[])this.inv()), IndexedSeq$.MODULE$.canBuildFrom())).filterNot((Function1)new TileApiary$$anonfun$getUpgrades.TileApiary$$anonfun$getUpgrades$1(this)));
    }
    
    public ApiaryModifiers getModifiers() {
        return this.mods();
    }
    
    public IErrorLogic getErrorLogic() {
        return (IErrorLogic)this.errorConditions();
    }
    
    public void onQueenDeath() {
        if (this.mods().isAutomated) {
            this.movePrincess_$eq(true);
        }
    }
    
    public void wearOutEquipment(final int amount) {
    }
    
    public boolean onPollenRetrieved(final IIndividual pollen) {
        if (this.mods().isCollectingPollen) {
            final ISpeciesRoot spRoot = pollen.getGenome().getSpeciesRoot();
            final ItemStack stack = spRoot.getMemberStack(pollen, (ISpeciesType)EnumGermlingType.POLLEN);
            this.addProduct(stack, true);
            return true;
        }
        return false;
    }
    
    public float getTerritoryModifier(final IBeeGenome genome, final float currentModifier) {
        return BoxesRunTime.unboxToFloat(Misc$.MODULE$.min((Seq)Predef$.MODULE$.wrapFloatArray(new float[] { this.mods().territory, 5.0f }), (Ordering)Ordering.Ordering$Float$.MODULE$));
    }
    
    public float getMutationModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        return this.mods().mutation;
    }
    
    public float getLifespanModifier(final IBeeGenome genome, final IBeeGenome mate, final float currentModifier) {
        return this.mods().lifespan;
    }
    
    public float getProductionModifier(final IBeeGenome genome, final float currentModifier) {
        return this.mods().production;
    }
    
    public float getFloweringModifier(final IBeeGenome genome, final float currentModifier) {
        return this.mods().flowering;
    }
    
    public float getGeneticDecay(final IBeeGenome genome, final float currentModifier) {
        return this.mods().geneticDecay;
    }
    
    public boolean isSealed() {
        return this.mods().isSealed;
    }
    
    public boolean isSelfLighted() {
        return this.mods().isSelfLighted;
    }
    
    public boolean isSunlightSimulated() {
        return this.mods().isSunlightSimulated;
    }
    
    public boolean isHellish() {
        final String func_110623_a = this.getModifiedBiome().getRegistryName().func_110623_a();
        final String s = "hell";
        if (func_110623_a == null) {
            if (s != null) {
                return false;
            }
        }
        else if (!func_110623_a.equals(s)) {
            return false;
        }
        return true;
        b = false;
        return b;
    }
    
    public World func_145831_w() {
        return this.field_145850_b;
    }
    
    public BlockPos getCoordinates() {
        return this.field_174879_c;
    }
    
    public World getWorldObj() {
        return this.field_145850_b;
    }
    
    public IBeeHousingInventory getBeeInventory() {
        return (IBeeHousingInventory)this;
    }
    
    public java.lang.Iterable<IBeeListener> getBeeListeners() {
        return (java.lang.Iterable<IBeeListener>)Collections.singletonList(this);
    }
    
    public java.lang.Iterable<IBeeModifier> getBeeModifiers() {
        return (java.lang.Iterable<IBeeModifier>)Collections.singletonList(this);
    }
    
    public IBeekeepingLogic getBeekeepingLogic() {
        return this.logic();
    }
    
    public Vec3d getBeeFXCoordinates() {
        return new Vec3d(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5);
    }
    
    public int getBlockLightValue() {
        return this.func_145831_w().func_175671_l(this.getCoordinates().func_177972_a(EnumFacing.UP));
    }
    
    public boolean canBlockSeeTheSky() {
        return this.func_145831_w().func_175710_j(this.getCoordinates().func_177967_a(EnumFacing.UP, 2));
    }
    
    public GameProfile getOwner() {
        return (GameProfile)DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.owner());
    }
    
    public EnumTemperature getTemperature() {
        return BiomeHelper.isBiomeHellish(this.getModifiedBiome()) ? EnumTemperature.HELLISH : EnumTemperature.getFromValue(this.getModifiedBiome().func_180626_a(this.field_174879_c) + this.mods().temperature);
    }
    
    public EnumHumidity getHumidity() {
        return EnumHumidity.getFromValue(this.getModifiedBiome().func_76727_i() + this.mods().humidity);
    }
    
    public boolean isRaining() {
        return this.field_145850_b.func_175727_C(this.field_174879_c.func_177984_a());
    }
    
    public void setQueen(final ItemStack stack) {
        this.func_70299_a(0, stack);
    }
    
    public void setDrone(final ItemStack stack) {
        this.func_70299_a(1, stack);
    }
    
    public ItemStack getQueen() {
        return this.func_70301_a(this.slots().queen());
    }
    
    public ItemStack getDrone() {
        return this.func_70301_a(this.slots().drone());
    }
    
    public boolean addProduct(final ItemStack product, final boolean all) {
        boolean func_190926_b;
        if (product.func_190926_b()) {
            func_190926_b = true;
        }
        else {
            ItemStack p = product;
            if (this.mods().isAutomated && this.beeRoot().isMember(product)) {
                p = ItemUtils$.MODULE$.addStackToSlots(p, (IInventory)this, (Iterable)this.slots().bees(), false);
            }
            p = ItemUtils$.MODULE$.addStackToSlots(p, (IInventory)this, (Iterable)this.slots().output(), false);
            func_190926_b = p.func_190926_b();
        }
        return func_190926_b;
    }
    
    public boolean isValidCover(final EnumFacing side, final ItemStack cover) {
        return true;
    }
    
    public NBTTagCompound afterTileBreakSave(final NBTTagCompound t) {
        Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).foreach((Function1)new TileApiary$$anonfun$afterTileBreakSave.TileApiary$$anonfun$afterTileBreakSave$1(this, t));
        return t;
    }
    
    public TileApiary() {
        DataSlotContainer$class.$init$((DataSlotContainer)this);
        TileDataSlots$class.$init$((TileDataSlots)this);
        CapabilityProvider$class.$init$((CapabilityProvider)this);
        BaseInventory$class.$init$((BaseInventory)this);
        InventoryTile$class.$init$((InventoryTile)this);
        PersistentInventoryTile$class.$init$((PersistentInventoryTile)this);
        SidedInventory$class.$init$((SidedInventory)this);
        TileKeepData$class.$init$((TileKeepData)this);
        TilePoweredBase$class.$init$((TilePoweredBase)this);
        TilePoweredRF$class.$init$(this);
        TileTicking$class.$init$((TileTicking)this);
        TilePoweredEU$class.$init$(this);
        TilePoweredTesla$class.$init$(this);
        TilePoweredForge$class.$init$(this);
        TileRSControllable$class.$init$(this);
        TileCoverable$class.$init$((TileCoverable)this);
        this.mods = new ApiaryModifiers();
        this.movePrincess = false;
        this.beeRoot = (IBeeRoot)AlleleManager.alleleRegistry.getSpeciesRoot("rootBees");
        this.power = new DataSlotPower("power", (DataSlotContainer)this);
        this.errorConditions = (DataSlotErrorStates)new DataSlotErrorStates("errors", (DataSlotContainer)this).setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.GUI(), UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.WORLD() }));
        this.owner = (DataSlotGameProfile)new DataSlotGameProfile("owner", (DataSlotContainer)this).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE() }));
        this.guiProgress = new DataSlotFloat("progress", (DataSlotContainer)this, DataSlotFloat$.MODULE$.apply$default$3());
        this.logic = this.beeRoot().createBeekeepingLogic((IBeeHousing)this);
        this.configurePower((PoweredMachine)this.cfg());
        this.hasLight = (DataSlotBoolean)new DataSlotBoolean("haslight", (DataSlotContainer)this, DataSlotBoolean$.MODULE$.apply$default$3()).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.WORLD() }));
        this.queen = (DataSlotOption<ItemStack>)new DataSlotOption("queen", (DataSlotContainer)this, (Type)PimpVanilla$.MODULE$.tItemStack()).setUpdate((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.WORLD() }));
        this.persistLoad().listen((Object)new TileApiary$$anonfun.TileApiary$$anonfun$4(this));
        this.tickCount = Random$.MODULE$.nextInt(256);
        this.clientTick().listen((Object)new TileApiary$$anonfun.TileApiary$$anonfun$1(this));
        this.sendClientUpdate().listen((Object)new TileApiary$$anonfun.TileApiary$$anonfun$5(this));
        this.serverTick().listen((Object)new TileApiary$$anonfun.TileApiary$$anonfun$2(this));
        this.errorConditions().onChange().listen((Object)new TileApiary$$anonfun.TileApiary$$anonfun$3(this));
    }
}
