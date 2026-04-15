// 
// Decompiled by Procyon v0.6.0
// 

package appeng.facade;

import java.io.IOException;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.Optional;
import appeng.items.parts.ItemFacade;
import appeng.api.AEApi;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.util.AEPartLocation;
import appeng.api.parts.IPartHost;
import appeng.api.parts.IFacadePart;
import appeng.parts.CableBusStorage;
import appeng.api.parts.IFacadeContainer;

public class FacadeContainer implements IFacadeContainer
{
    private final int facades = 6;
    private final CableBusStorage storage;
    
    public FacadeContainer(final CableBusStorage cbs) {
        this.storage = cbs;
    }
    
    @Override
    public boolean addFacade(final IFacadePart a) {
        if (this.getFacade(a.getSide()) == null) {
            this.storage.setFacade(a.getSide().ordinal(), a);
            return true;
        }
        return false;
    }
    
    @Override
    public void removeFacade(final IPartHost host, final AEPartLocation side) {
        if (side != null && side != AEPartLocation.INTERNAL && this.storage.getFacade(side.ordinal()) != null) {
            this.storage.setFacade(side.ordinal(), null);
            if (host != null) {
                host.markForUpdate();
            }
        }
    }
    
    @Override
    public IFacadePart getFacade(final AEPartLocation s) {
        return this.storage.getFacade(s.ordinal());
    }
    
    @Override
    public void rotateLeft() {
        final IFacadePart[] newFacades = new FacadePart[6];
        newFacades[AEPartLocation.UP.ordinal()] = this.storage.getFacade(AEPartLocation.UP.ordinal());
        newFacades[AEPartLocation.DOWN.ordinal()] = this.storage.getFacade(AEPartLocation.DOWN.ordinal());
        newFacades[AEPartLocation.EAST.ordinal()] = this.storage.getFacade(AEPartLocation.NORTH.ordinal());
        newFacades[AEPartLocation.SOUTH.ordinal()] = this.storage.getFacade(AEPartLocation.EAST.ordinal());
        newFacades[AEPartLocation.WEST.ordinal()] = this.storage.getFacade(AEPartLocation.SOUTH.ordinal());
        newFacades[AEPartLocation.NORTH.ordinal()] = this.storage.getFacade(AEPartLocation.WEST.ordinal());
        int x = 0;
        while (true) {
            final int n = x;
            this.getClass();
            if (n >= 6) {
                break;
            }
            this.storage.setFacade(x, newFacades[x]);
            ++x;
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound c) {
        int x = 0;
        while (true) {
            final int n = x;
            this.getClass();
            if (n >= 6) {
                break;
            }
            if (this.storage.getFacade(x) != null) {
                final NBTTagCompound data = new NBTTagCompound();
                this.storage.getFacade(x).getItemStack().func_77955_b(data);
                c.func_74782_a("facade:" + x, (NBTBase)data);
            }
            ++x;
        }
    }
    
    @Override
    public boolean readFromStream(final ByteBuf out) throws IOException {
        final int facadeSides = out.readByte();
        boolean changed = false;
        final int[] ids = new int[2];
        int x = 0;
        while (true) {
            final int n = x;
            this.getClass();
            if (n >= 6) {
                break;
            }
            final AEPartLocation side = AEPartLocation.fromOrdinal(x);
            final int ix = 1 << x;
            if ((facadeSides & ix) == ix) {
                ids[0] = out.readInt();
                ids[1] = out.readInt();
                ids[0] = Math.abs(ids[0]);
                final Optional<Item> maybeFacadeItem = AEApi.instance().definitions().items().facade().maybeItem();
                if (maybeFacadeItem.isPresent()) {
                    final ItemFacade ifa = maybeFacadeItem.get();
                    final ItemStack facade = ifa.createFromIDs(ids);
                    if (facade != null) {
                        changed = (changed || this.storage.getFacade(x) == null);
                        this.storage.setFacade(x, ifa.createPartFromItemStack(facade, side));
                    }
                }
            }
            else {
                changed = (changed || this.storage.getFacade(x) != null);
                this.storage.setFacade(x, null);
            }
            ++x;
        }
        return changed;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound c) {
        int x = 0;
        while (true) {
            final int n = x;
            this.getClass();
            if (n >= 6) {
                break;
            }
            this.storage.setFacade(x, null);
            final NBTTagCompound t = c.func_74775_l("facade:" + x);
            if (t != null) {
                final ItemStack is = new ItemStack(t);
                if (!is.func_190926_b()) {
                    final Item i = is.func_77973_b();
                    if (i instanceof IFacadeItem) {
                        this.storage.setFacade(x, ((IFacadeItem)i).createPartFromItemStack(is, AEPartLocation.fromOrdinal(x)));
                    }
                }
            }
            ++x;
        }
    }
    
    @Override
    public void writeToStream(final ByteBuf out) throws IOException {
        int facadeSides = 0;
        int x = 0;
        while (true) {
            final int n = x;
            this.getClass();
            if (n >= 6) {
                break;
            }
            if (this.getFacade(AEPartLocation.fromOrdinal(x)) != null) {
                facadeSides |= 1 << x;
            }
            ++x;
        }
        out.writeByte((int)(byte)facadeSides);
        x = 0;
        while (true) {
            final int n2 = x;
            this.getClass();
            if (n2 >= 6) {
                break;
            }
            final IFacadePart part = this.getFacade(AEPartLocation.fromOrdinal(x));
            if (part != null) {
                final int itemID = Item.func_150891_b(part.getItem());
                final int dmgValue = part.getItemDamage();
                out.writeInt(itemID * (part.notAEFacade() ? -1 : 1));
                out.writeInt(dmgValue);
            }
            ++x;
        }
    }
    
    @Override
    public boolean isEmpty() {
        int x = 0;
        while (true) {
            final int n = x;
            this.getClass();
            if (n >= 6) {
                return true;
            }
            if (this.storage.getFacade(x) != null) {
                return false;
            }
            ++x;
        }
    }
}
