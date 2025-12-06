package com.company.storeapi.util.validation;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ResultadoValidacao;
import com.company.storeapi.util.validation.core.Validator;
import com.company.storeapi.util.validation.rules.*;


import java.io.File;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.*;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

public final class SuperValidations {

    // ================================= MODE =================================

    private enum Mode {
        STRING, INT, LONG, DECIMAL,
        DATE, LOCAL_DATE, LOCAL_DATE_TIME,
        INSTANT, ZONED_DATE_TIME,
        COLLECTION, MAP, FILE, STREAM
    }

    private final String field;
    private final Mode mode;

    private final Validator<String> stringValidator       = Validator.criar();
    private final Validator<Integer> intValidator         = Validator.criar();
    private final Validator<Long> longValidator           = Validator.criar();
    private final Validator<BigDecimal> decimalValidator  = Validator.criar();
    private final Validator<Date> dateValidator           = Validator.criar();
    private final Validator<LocalDate> localDateValidator = Validator.criar();
    private final Validator<LocalDateTime> localDateTimeValidator = Validator.criar();
    private final Validator<Instant> instantValidator     = Validator.criar();
    private final Validator<ZonedDateTime> zonedDateTimeValidator = Validator.criar();
    private final Validator<Collection<?>> collectionValidator     = Validator.criar();
    private final Validator<Map<?,?>> mapValidator        = Validator.criar();
    private final Validator<File> fileValidator           = Validator.criar();
    private final Validator<InputStream> streamValidator  = Validator.criar();

    private SuperValidations(String field, Mode mode) {
        this.field = field;
        this.mode = mode;
    }

    // ============================== ENTRYPOINT ===============================

    public static SuperValidations string(String f)        { return new SuperValidations(f, Mode.STRING); }
    public static SuperValidations number(String f)        { return new SuperValidations(f, Mode.INT); }
    public static SuperValidations numberLong(String f)    { return new SuperValidations(f, Mode.LONG); }
    public static SuperValidations decimal(String f)       { return new SuperValidations(f, Mode.DECIMAL); }

    public static SuperValidations date(String f)          { return new SuperValidations(f, Mode.DATE); }
    public static SuperValidations localDate(String f)     { return new SuperValidations(f, Mode.LOCAL_DATE); }
    public static SuperValidations dateTime(String f)      { return new SuperValidations(f, Mode.LOCAL_DATE_TIME); }
    public static SuperValidations instant(String f)       { return new SuperValidations(f, Mode.INSTANT); }
    public static SuperValidations zonedDateTime(String f) { return new SuperValidations(f, Mode.ZONED_DATE_TIME); }

    public static SuperValidations collection(String f)    { return new SuperValidations(f, Mode.COLLECTION); }
    public static SuperValidations map(String f)           { return new SuperValidations(f, Mode.MAP); }
    public static SuperValidations file(String f)          { return new SuperValidations(f, Mode.FILE); }
    public static SuperValidations stream(String f)        { return new SuperValidations(f, Mode.STREAM); }


    // =============================== STRING RULES ===============================

    public SuperValidations notEmpty()      { return add(StringRules.notEmpty()); }
    public SuperValidations minLen(int min) { return add(StringRules.minLen(min)); }
    public SuperValidations maxLen(int max) { return add(StringRules.maxLen(max)); }
    public SuperValidations exactLen(int s) { return add(StringRules.exactLen(s)); }
    public SuperValidations matches(String r){ return add(StringRules.matches(r)); }
    public SuperValidations onlyLetters()   { return add(StringRules.onlyLetters()); }
    public SuperValidations onlyNumbers()   { return add(StringRules.onlyNumbers()); }

    public SuperValidations email() { return add(EmailRules.validEmail()); }
    public SuperValidations cpf()   { return add(CpfRules.validCpf()); }
    public SuperValidations cnpj()  { return add(CnpjRules.validCnpj()); }
    public SuperValidations telefoneBR() { return add(TelefoneRules.telefoneBR()); }
    public SuperValidations cepBR()      { return add(CepRules.cepBR()); }


    // =============================== NUMBER RULES ===============================

    public SuperValidations min(int v)   { return add(NumberRules.min(v)); }
    public SuperValidations max(int v)   { return add(NumberRules.max(v)); }
    public SuperValidations positive()   { return add(NumberRules.positive()); }
    public SuperValidations negative()   { return add(NumberRules.negative()); }
    public SuperValidations notZero()    { return add(NumberRules.notZero()); }

    public SuperValidations minLong(long v) { return add(NumberRules.minLong(v)); }
    public SuperValidations maxLong(long v) { return add(NumberRules.maxLong(v)); }
    public SuperValidations positiveLong()  { return add(NumberRules.positiveLong()); }
    public SuperValidations notZeroLong()   { return add(NumberRules.notZeroLong()); }


    // =============================== BIGDECIMAL RULES ===============================

    public SuperValidations decimalMin(BigDecimal v)   { return add(BigDecimalRules.min(v)); }
    public SuperValidations decimalMax(BigDecimal v)   { return add(BigDecimalRules.max(v)); }
    public SuperValidations positiveDecimal()          { return add(BigDecimalRules.positive()); }
    public SuperValidations positiveOrZero()           { return add(BigDecimalRules.positiveOrZero()); }
    public SuperValidations scale(int s)               { return add(BigDecimalRules.scale(s)); }
    public SuperValidations between(BigDecimal a, BigDecimal b) { return add(BigDecimalRules.between(a,b)); }


    // =============================== DATE RULES ===============================

    public SuperValidations notPast() {
        return switch (mode) {
            case DATE -> add(DateRules.notPast());
            case LOCAL_DATE -> add(LocalDateRules.notPast());
            case LOCAL_DATE_TIME -> add(LocalDateTimeRules.notPast());
            case INSTANT -> add(InstantRules.notPast());
            case ZONED_DATE_TIME -> add(ZonedDateTimeRules.after(ZonedDateTime.now()));
            default -> this;
        };
    }

    public SuperValidations notFuture() {
        return switch (mode) {
            case DATE -> add(DateRules.notFuture());
            case LOCAL_DATE -> add(LocalDateRules.notFuture());
            case LOCAL_DATE_TIME -> add(LocalDateTimeRules.notFuture());
            case INSTANT -> add(InstantRules.notFuture());
            case ZONED_DATE_TIME -> add(ZonedDateTimeRules.before(ZonedDateTime.now()));
            default -> this;
        };
    }

    public SuperValidations betweenDates(Object min, Object max) {
        return switch (mode) {
            case DATE -> add(DateRules.between((Date)min,(Date)max));
            case LOCAL_DATE -> add(LocalDateRules.between((LocalDate)min,(LocalDate)max));
            case LOCAL_DATE_TIME -> add(LocalDateTimeRules.between((LocalDateTime)min,(LocalDateTime)max));
            case INSTANT -> add(InstantRules.between((Instant)min,(Instant)max));
            case ZONED_DATE_TIME -> add(ZonedDateTimeRules.between((ZonedDateTime)min,(ZonedDateTime)max));
            default -> this;
        };
    }


    // =============================== COLLECTION RULES ===============================

    public SuperValidations listNotEmpty() { return add(CollectionRules.notEmpty()); }
    public SuperValidations listMin(int n) { return add(CollectionRules.minSize(n)); }
    public SuperValidations listMax(int n) { return add(CollectionRules.maxSize(n)); }
    public SuperValidations listNoNulls()  { return add(CollectionRules.noNulls()); }
    public SuperValidations listUnique()   { return add(CollectionRules.unique()); }


    // =============================== MAP RULES ===============================

    public SuperValidations mapNotEmpty()  { return add(MapRules.notEmpty()); }
    public SuperValidations mapMin(int n)  { return add(MapRules.sizeMin(n)); }
    public SuperValidations mapMax(int n)  { return add(MapRules.sizeMax(n)); }
    public SuperValidations mapNoNullKeys(){ return add(MapRules.noNullKeys()); }
    public SuperValidations mapNoNullVals(){ return add(MapRules.noNullValues()); }


    // =============================== FILE RULES ===============================

    public SuperValidations fileNotEmpty()         { return add(FileRules.notEmpty()); }
    public SuperValidations fileMax(long size)     { return add(FileRules.maxSize(size)); }
    public SuperValidations fileMin(long size)     { return add(FileRules.minSize(size)); }
    public SuperValidations fileExt(String...exts) { return add(FileRules.extension(exts)); }


    // =============================== STREAM RULES ===============================

    public SuperValidations streamMax(long bytes)  { return add(StreamRules.maxSize(bytes)); }
    public SuperValidations streamMin(long bytes)  { return add(StreamRules.minSize(bytes)); }


    // =============================== MIME / PDF / IMAGE / CSV ===============================

    public SuperValidations mime(String... types)       { return add(MimeRules.mimeAllowed(types)); }
    public SuperValidations pdf()                       { return add(PdfRules.validPdf()); }
    public SuperValidations imageMax(int w, int h)       { return add(ImageRules.maxResolution(w,h)); }
    public SuperValidations csvMinColumns(int min)      { return add(CsvRules.csvHeaderMinColumns(min)); }


    // =============================== NETWORK RULES ===============================

    public SuperValidations ipv4()                 { return add(Ipv4Rules.ipv4(false)); }
    public SuperValidations ipv4AllowLocalhost()   { return add(Ipv4Rules.ipv4(true)); }
    public SuperValidations urlFlex()              { return add(UrlRules.urlFlex()); }


    // =============================== INTERNAL ADD ===============================

    private SuperValidations add(Regra<?> regra) {
        switch (mode) {
            case STRING -> stringValidator.addRegra((Regra<String>) regra);
            case INT -> intValidator.addRegra((Regra<Integer>) regra);
            case LONG -> longValidator.addRegra((Regra<Long>) regra);
            case DECIMAL -> decimalValidator.addRegra((Regra<BigDecimal>) regra);
            case DATE -> dateValidator.addRegra((Regra<Date>) regra);
            case LOCAL_DATE -> localDateValidator.addRegra((Regra<LocalDate>) regra);
            case LOCAL_DATE_TIME -> localDateTimeValidator.addRegra((Regra<LocalDateTime>) regra);
            case INSTANT -> instantValidator.addRegra((Regra<Instant>) regra);
            case ZONED_DATE_TIME -> zonedDateTimeValidator.addRegra((Regra<ZonedDateTime>) regra);
            case COLLECTION -> collectionValidator.addRegra((Regra<Collection<?>>) regra);
            case MAP -> mapValidator.addRegra((Regra<Map<?,?>>) regra);
            case FILE -> fileValidator.addRegra((Regra<File>) regra);
            case STREAM -> streamValidator.addRegra((Regra<InputStream>) regra);
        }
        return this;
    }


    // =============================== EXECUÇÃO ===============================

    public void check(Object value) {
        switch (mode) {
            case STRING -> stringValidator.validateOrThrow((String)value);
            case INT -> intValidator.validateOrThrow((Integer)value);
            case LONG -> longValidator.validateOrThrow((Long)value);
            case DECIMAL -> decimalValidator.validateOrThrow((BigDecimal)value);
            case DATE -> dateValidator.validateOrThrow((Date)value);
            case LOCAL_DATE -> localDateValidator.validateOrThrow((LocalDate)value);
            case LOCAL_DATE_TIME -> localDateTimeValidator.validateOrThrow((LocalDateTime)value);
            case INSTANT -> instantValidator.validateOrThrow((Instant)value);
            case ZONED_DATE_TIME -> zonedDateTimeValidator.validateOrThrow((ZonedDateTime)value);
            case COLLECTION -> collectionValidator.validateOrThrow((Collection<?>)value);
            case MAP -> mapValidator.validateOrThrow((Map<?,?>)value);
            case FILE -> fileValidator.validateOrThrow((File)value);
            case STREAM -> streamValidator.validateOrThrow((InputStream)value);
        }
    }

    public ResultadoValidacao checkSilent(Object value) {
        return switch (mode) {
            case STRING -> stringValidator.validar((String)value);
            case INT -> intValidator.validar((Integer)value);
            case LONG -> longValidator.validar((Long)value);
            case DECIMAL -> decimalValidator.validar((BigDecimal)value);
            case DATE -> dateValidator.validar((Date)value);
            case LOCAL_DATE -> localDateValidator.validar((LocalDate)value);
            case LOCAL_DATE_TIME -> localDateTimeValidator.validar((LocalDateTime)value);
            case INSTANT -> instantValidator.validar((Instant)value);
            case ZONED_DATE_TIME -> zonedDateTimeValidator.validar((ZonedDateTime)value);
            case COLLECTION -> collectionValidator.validar((Collection<?>)value);
            case MAP -> mapValidator.validar((Map<?,?>)value);
            case FILE -> fileValidator.validar((File)value);
            case STREAM -> streamValidator.validar((InputStream)value);
        };
    }
}