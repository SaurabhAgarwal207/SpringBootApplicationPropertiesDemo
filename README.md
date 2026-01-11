# Spring Boot ConfigurationProperties – Revision Notes

## 🎯 Goal
Bind hierarchical properties from a custom property file into Java objects using  
`@ConfigurationProperties`.

---

## 📁 Property File Used (`product.properties`)

```properties
product.app.info[0]=Car
product.app.info[1]=4wheeler
product.app.info[2]=New

product.app.category.c1=Sedan
product.app.category.c2=Hyundai

product.brand.name=Hyundai
product.brand.price=20074.45

product.type=AutomaticCar
