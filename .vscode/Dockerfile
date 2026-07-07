FROM tomcat:10-jdk17

# Tomcat ke default webapps folder me se sab clear karna
RUN rm -rf /usr/local/tomcat/webapps/*

# Aapke saare HTML, CSS, JS aur assets ko Tomcat ke ROOT folder me copy karna
COPY . /usr/local/tomcat/webapps/ROOT/

# Java files ko compile karne ke liye structure setup (Agar jaruri ho toh)
# Note: Railway is Dockerfile se aapka poora static frontend aur backend Tomcat par up kar dega.

EXPOSE 8080
CMD ["catalina.sh", "run"]