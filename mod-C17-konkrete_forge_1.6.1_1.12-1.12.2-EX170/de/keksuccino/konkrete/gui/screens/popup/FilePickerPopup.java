// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.screens.popup;

import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.input.KeyboardData;
import java.util.Iterator;
import java.util.Comparator;
import java.util.Collections;
import com.google.common.io.Files;
import de.keksuccino.konkrete.gui.content.scrollarea.ScrollAreaEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.input.KeyboardHandler;
import java.util.ArrayList;
import javax.annotation.Nullable;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.util.function.Consumer;
import java.util.List;
import java.io.File;
import de.keksuccino.konkrete.gui.content.scrollarea.ScrollArea;
import java.awt.Color;
import net.minecraft.util.ResourceLocation;

public class FilePickerPopup extends Popup
{
    private static ResourceLocation fileIcon;
    private static ResourceLocation folderIcon;
    private static ResourceLocation backIcon;
    private static String lastpath;
    private boolean checklastpath;
    public Color overlayColor;
    private ScrollArea scroll;
    public File home;
    public File directory;
    private Popup fallback;
    private List<String> filetypes;
    private String filetypesString;
    private Consumer<File> callback;
    private int lastWidth;
    private int lastHeight;
    private AdvancedButton chooseButton;
    private AdvancedButton closeButton;
    private FileChooserEntry focused;
    
    public FilePickerPopup(final String directory, @Nullable final String home, @Nullable final Popup fallback, final boolean checkForLastPath, final Consumer<File> callback, @Nullable final String... filetypes) {
        super(240);
        this.overlayColor = new Color(26, 26, 26);
        this.filetypes = new ArrayList<String>();
        this.lastWidth = 0;
        this.lastHeight = 0;
        this.fallback = fallback;
        if (home != null) {
            this.home = new File(home);
        }
        this.directory = new File(directory);
        this.callback = callback;
        this.checklastpath = checkForLastPath;
        if (this.checklastpath && FilePickerPopup.lastpath != null) {
            final File f = new File(FilePickerPopup.lastpath);
            if (f.exists() && f.isDirectory()) {
                if (this.home != null) {
                    if (f.getAbsolutePath().replace("\\", "/").startsWith(this.home.getAbsolutePath().replace("\\", "/"))) {
                        this.directory = f;
                    }
                }
                else {
                    this.directory = f;
                }
            }
        }
        else {
            FilePickerPopup.lastpath = directory;
        }
        if (filetypes != null) {
            for (final String s : filetypes) {
                this.filetypes.add(s.toLowerCase());
                if (this.filetypesString == null) {
                    this.filetypesString = s.toUpperCase();
                }
                else {
                    this.filetypesString = this.filetypesString + ", " + s.toUpperCase();
                }
            }
        }
        if (this.filetypesString == null) {
            this.filetypesString = "ALL";
        }
        KeyboardHandler.addKeyPressedListener(this::onEnterPressed);
        KeyboardHandler.addKeyPressedListener(this::onEscapePressed);
        this.updateFileList();
        this.addButton(this.chooseButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.choosefile.choose", new String[0]), true, press -> {
            if (this.focused != null) {
                this.focused.onClick();
            }
            return;
        }));
        this.colorizePopupButton(this.chooseButton);
        this.addButton(this.closeButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.yesno.cancel", new String[0]), true, press -> {
            if (this.callback != null) {
                this.callback.accept(null);
            }
            this.setDisplayed(false);
            if (this.fallback != null) {
                PopupHandler.displayPopup(this.fallback);
            }
            return;
        }));
        this.colorizePopupButton(this.closeButton);
    }
    
    public FilePickerPopup(final String directory, @Nullable final String home, @Nullable final Popup fallback, final boolean checkForLastPath, final Consumer<File> callback) {
        this(directory, home, fallback, checkForLastPath, callback, (String[])null);
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        super.render(mouseX, mouseY, renderIn);
        if (this.lastWidth != renderIn.field_146294_l || this.lastHeight != renderIn.field_146295_m) {
            this.updateFileList();
            this.focused = null;
        }
        this.lastWidth = renderIn.field_146294_l;
        this.lastHeight = renderIn.field_146295_m;
        this.scroll.height = renderIn.field_146295_m - 100;
        this.scroll.y = 40;
        this.scroll.x = renderIn.field_146294_l / 2 - this.scroll.width / 2;
        this.scroll.render();
        func_73734_a(0, 0, renderIn.field_146294_l, 40, this.overlayColor.getRGB());
        func_73734_a(0, renderIn.field_146295_m - 60, renderIn.field_146294_l, renderIn.field_146295_m, this.overlayColor.getRGB());
        this.func_73732_a(Minecraft.func_71410_x().field_71466_p, "§l" + Locals.localize("popup.choosefile.title", new String[0]), renderIn.field_146294_l / 2, 17, Color.WHITE.getRGB());
        if (this.filetypesString != null) {
            this.func_73732_a(Minecraft.func_71410_x().field_71466_p, Locals.localize("popup.choosefile.supported", new String[0]) + " " + this.filetypesString, renderIn.field_146294_l / 2, renderIn.field_146295_m - 50, Color.WHITE.getRGB());
            this.chooseButton.field_146128_h = renderIn.field_146294_l / 2 - this.chooseButton.field_146120_f - 5;
            this.chooseButton.field_146129_i = renderIn.field_146295_m - 30;
            this.closeButton.field_146128_h = renderIn.field_146294_l / 2 + 5;
            this.closeButton.field_146129_i = renderIn.field_146295_m - 30;
        }
        else {
            this.chooseButton.field_146128_h = renderIn.field_146294_l / 2 - this.chooseButton.field_146120_f - 5;
            this.chooseButton.field_146129_i = renderIn.field_146295_m - 40;
            this.closeButton.field_146128_h = renderIn.field_146294_l / 2 + 5;
            this.closeButton.field_146129_i = renderIn.field_146295_m - 40;
        }
        this.renderButtons(mouseX, mouseY);
        if (this.focused != null && !this.focused.focused) {
            this.focused = null;
        }
    }
    
    public void updateFileList() {
        this.scroll = new ScrollArea(0, 0, 200, 0);
        this.scroll.backgroundColor = new Color(255, 255, 255, 20);
        if (this.directory.exists() && this.directory.isDirectory()) {
            final File parent = this.directory.getAbsoluteFile().getParentFile();
            if (this.home != null) {
                if (parent != null && parent.getAbsolutePath().replace("\\", "/").startsWith(this.home.getAbsolutePath().replace("\\", "/")) && parent.exists() && parent.isDirectory()) {
                    this.scroll.addEntry(new FileChooserEntry(null, this, FileChooserEntry.Type.BACK));
                }
            }
            else if (parent != null && parent.exists() && parent.isDirectory()) {
                this.scroll.addEntry(new FileChooserEntry(null, this, FileChooserEntry.Type.BACK));
            }
            final List<String> folders = new ArrayList<String>();
            final List<String> files = new ArrayList<String>();
            for (final File f : this.directory.listFiles()) {
                if (f.isDirectory()) {
                    folders.add(f.getPath());
                }
                else if (!this.filetypes.isEmpty()) {
                    if (this.filetypes.contains(Files.getFileExtension(f.getName().toLowerCase()))) {
                        files.add(f.getPath());
                    }
                }
                else {
                    files.add(f.getPath());
                }
            }
            Collections.sort(folders, String.CASE_INSENSITIVE_ORDER);
            Collections.sort(files, String.CASE_INSENSITIVE_ORDER);
            for (final String s : folders) {
                final File f2 = new File(s);
                this.scroll.addEntry(new FileChooserEntry(f2, this, FileChooserEntry.Type.FOLDER));
            }
            for (final String s : files) {
                final File f2 = new File(s);
                this.scroll.addEntry(new FileChooserEntry(f2, this, FileChooserEntry.Type.FILE));
            }
        }
    }
    
    public void onEnterPressed(final KeyboardData d) {
        if (d.keycode == 257 && this.isDisplayed() && this.focused != null) {
            this.focused.onClick();
        }
    }
    
    public void onEscapePressed(final KeyboardData d) {
        if (d.keycode == 256 && this.isDisplayed()) {
            if (this.callback != null) {
                this.callback.accept(null);
            }
            this.setDisplayed(false);
            if (this.fallback != null) {
                PopupHandler.displayPopup(this.fallback);
            }
        }
    }
    
    static {
        FilePickerPopup.fileIcon = new ResourceLocation("keksuccino", "filechooser/file_icon.png");
        FilePickerPopup.folderIcon = new ResourceLocation("keksuccino", "filechooser/folder_icon.png");
        FilePickerPopup.backIcon = new ResourceLocation("keksuccino", "filechooser/back_icon.png");
    }
    
    public static class FileChooserEntry extends ScrollAreaEntry
    {
        public File file;
        public Type type;
        public FilePickerPopup filechooser;
        private int clickTick;
        private boolean clickPre;
        private boolean click;
        private boolean focused;
        
        public FileChooserEntry(final File file, final FilePickerPopup filechooser, final Type type) {
            super(filechooser.scroll);
            this.clickTick = 0;
            this.clickPre = false;
            this.click = false;
            this.focused = false;
            this.file = file;
            this.type = type;
            this.filechooser = filechooser;
        }
        
        @Override
        public void render() {
            if (this.isHovered() && this.isVisible() && MouseInput.isLeftMouseDown()) {
                this.focused = true;
                this.filechooser.focused = this;
                if (!this.click) {
                    this.clickPre = true;
                    this.clickTick = 0;
                }
            }
            if (!this.isHovered() && MouseInput.isLeftMouseDown()) {
                this.focused = false;
            }
            super.render();
        }
        
        @Override
        public void renderEntry() {
            GlStateManager.func_179147_l();
            if (this.type == Type.FILE) {
                Minecraft.func_71410_x().func_110434_K().func_110577_a(FilePickerPopup.fileIcon);
            }
            if (this.type == Type.FOLDER) {
                Minecraft.func_71410_x().func_110434_K().func_110577_a(FilePickerPopup.folderIcon);
            }
            if (this.type == Type.BACK) {
                Minecraft.func_71410_x().func_110434_K().func_110577_a(FilePickerPopup.backIcon);
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            func_146110_a(this.x, this.y, 0.0f, 0.0f, 20, 20, 20.0f, 20.0f);
            if (this.type == Type.BACK) {
                Minecraft.func_71410_x().field_71466_p.func_175063_a(Locals.localize("popup.choosefile.back", new String[0]), (float)(this.x + 30), (float)(this.y + 7), Color.WHITE.getRGB());
            }
            else {
                Minecraft.func_71410_x().field_71466_p.func_175063_a(this.file.getName(), (float)(this.x + 30), (float)(this.y + 7), Color.WHITE.getRGB());
            }
            if (!MouseInput.isLeftMouseDown() && this.clickPre) {
                this.click = true;
                this.clickPre = false;
                this.clickTick = 0;
            }
            if (this.click) {
                if (this.clickTick < 15) {
                    ++this.clickTick;
                }
                else {
                    this.click = false;
                    this.clickTick = 0;
                }
                if (MouseInput.isLeftMouseDown() && this.isHovered()) {
                    this.onClick();
                    this.click = false;
                    this.clickTick = 0;
                }
            }
            if (this.focused) {
                this.renderBorder();
            }
        }
        
        private void renderBorder() {
            func_73734_a(this.x, this.y, this.x + 1, this.y + this.getHeight(), Color.WHITE.getRGB());
            func_73734_a(this.x + this.getWidth() - 1, this.y, this.x + this.getWidth(), this.y + this.getHeight(), Color.WHITE.getRGB());
            func_73734_a(this.x, this.y, this.x + this.getWidth(), this.y + 1, Color.WHITE.getRGB());
            func_73734_a(this.x, this.y + this.getHeight() - 1, this.x + this.getWidth(), this.y + this.getHeight(), Color.WHITE.getRGB());
        }
        
        public void onClick() {
            if (this.type == Type.BACK) {
                final File parent = this.filechooser.directory.getParentFile();
                if (parent.exists() && parent.isDirectory()) {
                    String home = null;
                    if (this.filechooser.home != null) {
                        home = this.filechooser.home.getPath();
                    }
                    PopupHandler.displayPopup(new FilePickerPopup(parent.getPath(), home, this.filechooser.fallback, false, this.filechooser.callback, (String[])this.filechooser.filetypes.toArray(new String[0])));
                }
            }
            if (this.type == Type.FOLDER) {
                String home2 = null;
                if (this.filechooser.home != null) {
                    home2 = this.filechooser.home.getPath();
                }
                PopupHandler.displayPopup(new FilePickerPopup(this.file.getPath(), home2, this.filechooser.fallback, false, this.filechooser.callback, (String[])this.filechooser.filetypes.toArray(new String[0])));
            }
            if (this.type == Type.FILE) {
                if (this.filechooser.callback != null) {
                    this.filechooser.callback.accept(new File(this.file.getAbsolutePath().replace("\\", "/")));
                }
                this.filechooser.setDisplayed(false);
                if (this.filechooser.fallback != null) {
                    PopupHandler.displayPopup(this.filechooser.fallback);
                }
            }
        }
        
        @Override
        public int getHeight() {
            return 20;
        }
        
        public enum Type
        {
            FILE, 
            FOLDER, 
            BACK;
        }
    }
}
