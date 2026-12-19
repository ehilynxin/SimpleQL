/**
 * The main SimpleQL module.
 */
module SimpleQL {
    requires java.sql;
    requires org.slf4j;
    exports in.ehilynx.simple_ql;
    exports in.ehilynx.simple_ql.exception;
    exports in.ehilynx.simple_ql.annotation;
    exports in.ehilynx.simple_ql.data;
    exports in.ehilynx.simple_ql.implementor;
    exports in.ehilynx.simple_ql.query;
    exports in.ehilynx.simple_ql.thread;
}