package com.website.linenshop.entity;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "client")
public class UserEntity implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "firstname", nullable = false, length = 30)
    private String name;

    @Column(name = "surname", nullable = false, length = 30)
    private String surname;

    @Column(name = "lastname", length = 30)
    private String lastName;

    @Column(name = "phonenumber", nullable = false, unique = true, length = 20)
    private String phoneNum;

    @Column(name = "clientlogin", nullable = false, unique = true, length = 20)
    private String login;

    @Column(name = "clientpassword", nullable = false)
    private String password;

    @Column(name = "first_name", nullable = false, length = 100)
    private String legacyFirstName;

    @Column(name = "last_name", nullable = false, length = 100)
    private String legacyLastName;

    @Column(name = "phone", nullable = false, length = 20)
    private String legacyPhone;

    @Column(name = "email", nullable = false, length = 255)
    private String legacyEmail;

    @Column(name = "password_hash", nullable = false)
    private String legacyPasswordHash;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private RoleEntity role;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ReviewEntity> reviews = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderEntity> orders = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PaymentEntity> payments = new ArrayList<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        this.legacyFirstName = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
        this.legacyLastName = surname;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
        this.legacyPhone = phoneNum;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
        if (legacyEmail == null || legacyEmail.endsWith("@auto.local")) {
            this.legacyEmail = generateFallbackEmail(login);
        }
    }

    @Override
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
        this.legacyPasswordHash = password;
    }

    public RoleEntity getRole() {
        return role;
    }

    public void setRole(RoleEntity role) {
        this.role = role;
    }

    public List<ReviewEntity> getReviews() {
        return reviews;
    }

    public void setReviews(List<ReviewEntity> reviews) {
        this.reviews = reviews;
    }

    public List<OrderEntity> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderEntity> orders) {
        this.orders = orders;
    }

    public List<PaymentEntity> getPayments() {
        return payments;
    }

    public void setPayments(List<PaymentEntity> payments) {
        this.payments = payments;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(role);
    }

    @Override
    public String getUsername() {
        return login;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public void addReview(ReviewEntity review) {
        reviews.add(review);
        review.setUser(this);
    }

    public void removeReview(ReviewEntity review) {
        reviews.remove(review);
        review.setUser(null);
    }

    public void addOrder(OrderEntity order) {
        orders.add(order);
        order.setUser(this);
    }

    public void removeOrder(OrderEntity order) {
        orders.remove(order);
        order.setUser(null);
    }

    public void addPayment(PaymentEntity payment) {
        payments.add(payment);
        payment.setUser(this);
    }

    public void removePayment(PaymentEntity payment) {
        payments.remove(payment);
        payment.setUser(null);
    }

    @PrePersist
    @PreUpdate
    private void syncLegacyColumns() {
        if (legacyFirstName == null && name != null) {
            legacyFirstName = name;
        }
        if (legacyLastName == null) {
            legacyLastName = (surname != null ? surname : lastName);
        }
        if (legacyPhone == null) {
            legacyPhone = phoneNum;
        }
        if (legacyEmail == null) {
            legacyEmail = generateFallbackEmail(login);
        }
        if (legacyPasswordHash == null) {
            legacyPasswordHash = password;
        }
    }

    private String generateFallbackEmail(String base) {
        if (base == null || base.isBlank()) {
            return "user" + System.currentTimeMillis() + "@auto.local";
        }
        return base + "@auto.local";
    }
}
