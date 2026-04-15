// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown;

import com.brandon3055.brandonscore.utils.LogHelperBC;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.MarkerElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.HAlign;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.TextElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl.TableVisitorImpl;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.TableElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.TableVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.TableDefinition;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl.RuleVisitorImpl;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.RuleElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.RuleVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl.EntityVisitorImpl;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.EntityElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.EntityVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl.LinkVisitorImpl;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.LinkElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.LinkVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl.ImageVisitorImpl;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.ImageElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.ImageVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl.RecipeVisitorImpl;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.RecipeElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.RecipeVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.MDElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl.StackVisitorImpl;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.StackElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.StackVisitor;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.MarkdownVisitor;

public class MDElementFactory extends MarkdownVisitor
{
    private static Pattern obf;
    private static Pattern bold;
    private static Pattern italic;
    private static Pattern strike;
    private static Pattern tablePat;
    private static Pattern underline;
    private MDElementContainer container;
    private boolean colourOverridden;
    private Supplier<Integer> colourSupplier;
    private boolean shadow;
    private int colourOverride;
    private int lineElements;
    private boolean formatLine;
    public boolean truncateNewLines;
    
    public MDElementFactory(final MDElementContainer container) {
        this.colourOverridden = false;
        this.colourSupplier = (() -> 0);
        this.shadow = false;
        this.colourOverride = 0;
        this.lineElements = 0;
        this.formatLine = false;
        this.truncateNewLines = true;
        this.container = container;
        container.lastFactory = this;
    }
    
    @Override
    public void startVisit() {
    }
    
    @Override
    public void startLine() {
    }
    
    @Override
    public StackVisitor visitStack(final String stackString) {
        final StackElement element = new StackElement(stackString);
        final StackVisitor visitor = new StackVisitorImpl(element);
        this.addElement(element);
        return visitor;
    }
    
    @Override
    public RecipeVisitor visitRecipe(final String stackString) {
        final RecipeElement element = new RecipeElement(stackString);
        final RecipeVisitor visitor = new RecipeVisitorImpl(element);
        this.addElement(element);
        return visitor;
    }
    
    @Override
    public ImageVisitor visitImage(final String imageURL) {
        final ImageElement element = new ImageElement(this.container, imageURL);
        final ImageVisitor visitor = new ImageVisitorImpl(element);
        this.addElement(element);
        return visitor;
    }
    
    @Override
    public LinkVisitor visitLink(final String linkTarget) {
        final LinkElement element = new LinkElement(this.container, linkTarget);
        final LinkVisitor visitor = new LinkVisitorImpl(element);
        element.shadow = this.shadow;
        element.defaultColour = (this.colourOverridden ? (() -> this.colourOverride) : this.colourSupplier);
        this.addElement(element);
        return visitor;
    }
    
    @Override
    public EntityVisitor visitEntity(final String regName) {
        final EntityElement element = new EntityElement(regName);
        final EntityVisitor visitor = new EntityVisitorImpl(element);
        this.addElement(element);
        return visitor;
    }
    
    @Override
    public RuleVisitor visitRule() {
        final RuleElement element = new RuleElement();
        final RuleVisitor visitor = new RuleVisitorImpl(element);
        this.addElement(element);
        return visitor;
    }
    
    @Override
    public TableVisitor visitTable(final TableDefinition definition) {
        final TableElement element = new TableElement(this.container, definition);
        final TableVisitor visitor = new TableVisitorImpl(element);
        this.addElement(element);
        return visitor;
    }
    
    @Override
    public void visitHeading(String text, final int heading, final boolean underlineDefinition) {
        text = applyTextFormatting(text);
        final TextElement element = new TextElement(text, heading);
        element.colour = (this.colourOverridden ? (() -> this.colourOverride) : this.colourSupplier);
        element.shadow = this.shadow;
        this.addElement(element);
    }
    
    @Override
    public void visitText(String text) {
        text = applyTextFormatting(text);
        final TextElement element = new TextElement(text, 0);
        element.colour = (this.colourOverridden ? (() -> this.colourOverride) : this.colourSupplier);
        element.shadow = this.shadow;
        this.addElement(element);
    }
    
    @Override
    public void visitAlignment(final HAlign alignment) {
        this.addElement(MarkerElement.forAlignment(alignment));
    }
    
    @Override
    public void visitShadow(final boolean enable) {
        this.shadow = enable;
        this.formatLine = true;
    }
    
    @Override
    public void visitColour(final int argb) {
        this.colourOverride = argb;
        this.colourOverridden = true;
        this.formatLine = true;
    }
    
    @Override
    public void visitComment(final String comment) {
    }
    
    @Override
    public void visitSkipped(final String skipped) {
    }
    
    @Override
    public void endLine() {
        if (this.lineElements > 0) {
            this.colourOverridden = false;
            this.formatLine = false;
            this.lineElements = 0;
        }
        else if (this.formatLine) {
            return;
        }
        final List<MDElementBase> eList = this.container.getElements();
        if (!this.truncateNewLines || eList.size() < 2 || !MarkerElement.isNewLine(eList.get(eList.size() - 1)) || !MarkerElement.isNewLine(eList.get(eList.size() - 2))) {
            this.addElement(new MarkerElement(MarkerElement.Type.NEW_LINE));
        }
    }
    
    @Override
    public void endVisit() {
    }
    
    private void addElement(final MDElementBase element) {
        if (!(element instanceof MarkerElement)) {
            ++this.lineElements;
        }
        if (!element.getError().isEmpty()) {
            this.addErrorElement(element);
        }
        else {
            this.container.addElement(element);
        }
    }
    
    private void addErrorElement(final MDElementBase erredElement) {
        final TextElement error = new TextElement(erredElement.getError(), 0);
        error.colour = (() -> 16711680);
        this.addElement(error);
    }
    
    @Override
    public void visitError(final String errorMessage) {
        final TextElement error = new TextElement("\n" + errorMessage + "\n", 0);
        error.colour = (() -> 16711680);
        this.addElement(error);
    }
    
    public void setColourSupplier(final Supplier<Integer> colourSupplier) {
        this.colourSupplier = colourSupplier;
    }
    
    public void inherit(final MDElementFactory parentFactory) {
        this.colourSupplier = parentFactory.colourSupplier;
    }
    
    private static String applyTextFormatting(String input) {
        int escape;
        for (input = input.replaceAll("\t", ""), escape = 0; MDElementFactory.bold.matcher(input).find() && escape++ < 1000; input = input.replaceFirst("(\\*\\*)", "§l").replaceFirst("(\\*\\*)", "§l")) {}
        while (MDElementFactory.italic.matcher(input).find() && escape++ < 1000) {
            input = input.replaceFirst("(\\*)", "§o").replaceFirst("(\\*)", "§o");
        }
        while (MDElementFactory.underline.matcher(input).find() && escape++ < 1000) {
            input = input.replaceFirst("(__)", "§n").replaceFirst("(__)", "§n");
        }
        while (MDElementFactory.strike.matcher(input).find() && escape++ < 1000) {
            input = input.replaceFirst("(~~)", "§m").replaceFirst("(~~)", "§m");
        }
        while (MDElementFactory.obf.matcher(input).find() && escape++ < 1000) {
            input = input.replaceFirst("(~\\?~)", "§k").replaceFirst("(~\\?~)", "§k");
        }
        if (escape >= 1000) {
            LogHelperBC.dev((Object)"Escape!");
        }
        return input;
    }
    
    static {
        MDElementFactory.obf = Pattern.compile("(?<=[^\\\\]|^)(~\\?~.*~\\?~)");
        MDElementFactory.bold = Pattern.compile("(?<=[^\\\\]|^)(\\*\\*.*\\*\\*)");
        MDElementFactory.italic = Pattern.compile("(?<=[^\\\\]|^)(\\*.*\\*)");
        MDElementFactory.strike = Pattern.compile("(?<=[^\\\\]|^)(~~.*~~)");
        MDElementFactory.tablePat = Pattern.compile("(?<=[^\\\\]|^)(§table\\[[^]]*])");
        MDElementFactory.underline = Pattern.compile("(?<=[^\\\\]|^)(__.*__)");
    }
}
