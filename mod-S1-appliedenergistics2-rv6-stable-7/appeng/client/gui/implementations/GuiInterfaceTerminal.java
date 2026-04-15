// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import appeng.api.storage.IStorageChannel;
import java.util.HashSet;
import net.minecraft.nbt.NBTTagList;
import appeng.util.Platform;
import appeng.api.AEApi;
import appeng.api.storage.channels.IItemStorageChannel;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import net.minecraft.inventory.Slot;
import java.util.Iterator;
import appeng.client.me.SlotDisconnected;
import appeng.core.localization.GuiText;
import net.minecraft.client.gui.FontRenderer;
import appeng.client.gui.widgets.GuiScrollbar;
import java.util.WeakHashMap;
import net.minecraft.inventory.Container;
import appeng.container.implementations.ContainerInterfaceTerminal;
import appeng.parts.reporting.PartInterfaceTerminal;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.MEGuiTextField;
import java.util.Set;
import java.util.Map;
import java.util.ArrayList;
import com.google.common.collect.HashMultimap;
import appeng.client.me.ClientDCInternalInv;
import java.util.HashMap;
import appeng.client.gui.AEBaseGui;

public class GuiInterfaceTerminal extends AEBaseGui
{
    private static final int LINES_ON_PAGE = 6;
    private final int offsetX = 9;
    private final HashMap<Long, ClientDCInternalInv> byId;
    private final HashMultimap<String, ClientDCInternalInv> byName;
    private final ArrayList<String> names;
    private final ArrayList<Object> lines;
    private final Map<String, Set<Object>> cachedSearches;
    private boolean refreshList;
    private MEGuiTextField searchField;
    
    public GuiInterfaceTerminal(final InventoryPlayer inventoryPlayer, final PartInterfaceTerminal te) {
        super(new ContainerInterfaceTerminal(inventoryPlayer, te));
        this.byId = new HashMap<Long, ClientDCInternalInv>();
        this.byName = (HashMultimap<String, ClientDCInternalInv>)HashMultimap.create();
        this.names = new ArrayList<String>();
        this.lines = new ArrayList<Object>();
        this.cachedSearches = new WeakHashMap<String, Set<Object>>();
        this.refreshList = false;
        final GuiScrollbar scrollbar = new GuiScrollbar();
        this.setScrollBar(scrollbar);
        this.field_146999_f = 195;
        this.field_147000_g = 222;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.getScrollBar().setLeft(175);
        this.getScrollBar().setHeight(106);
        this.getScrollBar().setTop(18);
        final FontRenderer field_146289_q = this.field_146289_q;
        final int field_147003_i = this.field_147003_i;
        final int n = 104;
        this.getClass();
        (this.searchField = new MEGuiTextField(field_146289_q, field_147003_i + Math.max(n, 9), this.field_147009_r + 4, 65, 12)).func_146185_a(false);
        this.searchField.func_146203_f(25);
        this.searchField.func_146193_g(16777215);
        this.searchField.func_146189_e(true);
        this.searchField.func_146195_b(true);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.InterfaceTerminal.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
        final int ex = this.getScrollBar().getCurrentScroll();
        final Iterator<Slot> o = this.field_147002_h.field_75151_b.iterator();
        while (o.hasNext()) {
            if (o.next() instanceof SlotDisconnected) {
                o.remove();
            }
        }
        int offset = 17;
        for (int x = 0; x < 6 && ex + x < this.lines.size(); ++x) {
            final Object lineObj = this.lines.get(ex + x);
            if (lineObj instanceof ClientDCInternalInv) {
                final ClientDCInternalInv inv = (ClientDCInternalInv)lineObj;
                for (int z = 0; z < inv.getInventory().getSlots(); ++z) {
                    this.field_147002_h.field_75151_b.add(new SlotDisconnected(inv, z, z * 18 + 8, 1 + offset));
                }
            }
            else if (lineObj instanceof String) {
                String name = (String)lineObj;
                final int rows = this.byName.get((Object)name).size();
                if (rows > 1) {
                    name = name + " (" + rows + ')';
                }
                while (name.length() > 2 && this.field_146289_q.func_78256_a(name) > 155) {
                    name = name.substring(0, name.length() - 1);
                }
                this.field_146289_q.func_78276_b(name, 10, 6 + offset, 4210752);
            }
            offset += 18;
        }
    }
    
    @Override
    protected void func_73864_a(final int xCoord, final int yCoord, final int btn) throws IOException {
        this.searchField.func_146192_a(xCoord, yCoord, btn);
        if (btn == 1 && this.searchField.isMouseIn(xCoord, yCoord)) {
            this.searchField.func_146180_a("");
            this.refreshList();
        }
        super.func_73864_a(xCoord, yCoord, btn);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/interfaceterminal.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
        int offset = 17;
        for (int ex = this.getScrollBar().getCurrentScroll(), x = 0; x < 6 && ex + x < this.lines.size(); ++x) {
            final Object lineObj = this.lines.get(ex + x);
            if (lineObj instanceof ClientDCInternalInv) {
                final ClientDCInternalInv inv = (ClientDCInternalInv)lineObj;
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                final int width = inv.getInventory().getSlots() * 18;
                this.func_73729_b(offsetX + 7, offsetY + offset, 7, 139, width, 18);
            }
            offset += 18;
        }
        if (this.searchField != null) {
            this.searchField.func_146194_f();
        }
    }
    
    protected void func_73869_a(final char character, final int key) throws IOException {
        if (!this.func_146983_a(key)) {
            if (character == ' ' && this.searchField.func_146179_b().isEmpty()) {
                return;
            }
            if (this.searchField.func_146201_a(character, key)) {
                this.refreshList();
            }
            else {
                super.func_73869_a(character, key);
            }
        }
    }
    
    public void postUpdate(final NBTTagCompound in) {
        if (in.func_74767_n("clear")) {
            this.byId.clear();
            this.refreshList = true;
        }
        for (final Object oKey : in.func_150296_c()) {
            final String key = (String)oKey;
            if (key.startsWith("=")) {
                try {
                    final long id = Long.parseLong(key.substring(1), 36);
                    final NBTTagCompound invData = in.func_74775_l(key);
                    final ClientDCInternalInv current = this.getById(id, invData.func_74763_f("sortBy"), invData.func_74779_i("un"));
                    for (int x = 0; x < current.getInventory().getSlots(); ++x) {
                        final String which = Integer.toString(x);
                        if (invData.func_74764_b(which)) {
                            current.getInventory().setStackInSlot(x, new ItemStack(invData.func_74775_l(which)));
                        }
                    }
                }
                catch (final NumberFormatException ex) {}
            }
        }
        if (this.refreshList) {
            this.refreshList = false;
            this.cachedSearches.clear();
            this.refreshList();
        }
    }
    
    private void refreshList() {
        this.byName.clear();
        final String searchFilterLowerCase = this.searchField.func_146179_b().toLowerCase();
        final Set<Object> cachedSearch = this.getCacheForSearchTerm(searchFilterLowerCase);
        final boolean rebuild = cachedSearch.isEmpty();
        for (final ClientDCInternalInv entry : this.byId.values()) {
            if (!rebuild && !cachedSearch.contains(entry)) {
                continue;
            }
            boolean found = searchFilterLowerCase.isEmpty();
            if (!found && !searchFilterLowerCase.isEmpty()) {
                for (final ItemStack itemStack : entry.getInventory()) {
                    found = this.itemStackMatchesSearchTerm(itemStack, searchFilterLowerCase);
                    if (found) {
                        break;
                    }
                }
            }
            if (found || entry.getName().toLowerCase().contains(searchFilterLowerCase)) {
                this.byName.put((Object)entry.getName(), (Object)entry);
                cachedSearch.add(entry);
            }
            else {
                cachedSearch.remove(entry);
            }
        }
        this.names.clear();
        this.names.addAll(this.byName.keySet());
        Collections.sort(this.names);
        this.lines.clear();
        this.lines.ensureCapacity(this.getMaxRows());
        for (final String n : this.names) {
            this.lines.add(n);
            final ArrayList<ClientDCInternalInv> clientInventories = new ArrayList<ClientDCInternalInv>();
            clientInventories.addAll(this.byName.get((Object)n));
            Collections.sort(clientInventories);
            this.lines.addAll(clientInventories);
        }
        this.getScrollBar().setRange(0, this.lines.size() - 6, 2);
    }
    
    private boolean itemStackMatchesSearchTerm(final ItemStack itemStack, final String searchTerm) {
        if (itemStack.func_190926_b()) {
            return false;
        }
        final NBTTagCompound encodedValue = itemStack.func_77978_p();
        if (encodedValue == null) {
            return false;
        }
        final NBTTagList outTag = encodedValue.func_150295_c("out", 10);
        for (int i = 0; i < outTag.func_74745_c(); ++i) {
            final ItemStack parsedItemStack = new ItemStack(outTag.func_150305_b(i));
            if (!parsedItemStack.func_190926_b()) {
                final String displayName = Platform.getItemDisplayName(((IStorageChannel<Object>)AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class)).createStack(parsedItemStack)).toLowerCase();
                if (displayName.contains(searchTerm)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private Set<Object> getCacheForSearchTerm(final String searchTerm) {
        if (!this.cachedSearches.containsKey(searchTerm)) {
            this.cachedSearches.put(searchTerm, new HashSet<Object>());
        }
        final Set<Object> cache = this.cachedSearches.get(searchTerm);
        if (cache.isEmpty() && searchTerm.length() > 1) {
            cache.addAll(this.getCacheForSearchTerm(searchTerm.substring(0, searchTerm.length() - 1)));
            return cache;
        }
        return cache;
    }
    
    private int getMaxRows() {
        return this.names.size() + this.byId.size();
    }
    
    private ClientDCInternalInv getById(final long id, final long sortBy, final String string) {
        ClientDCInternalInv o = this.byId.get(id);
        if (o == null) {
            this.byId.put(id, o = new ClientDCInternalInv(9, id, sortBy, string));
            this.refreshList = true;
        }
        return o;
    }
}
