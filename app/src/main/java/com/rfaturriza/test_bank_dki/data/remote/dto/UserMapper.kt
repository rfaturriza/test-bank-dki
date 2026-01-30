package com.rfaturriza.test_bank_dki.data.remote.dto

import com.rfaturriza.test_bank_dki.domain.model.Address
import com.rfaturriza.test_bank_dki.domain.model.Company
import com.rfaturriza.test_bank_dki.domain.model.Geo
import com.rfaturriza.test_bank_dki.domain.model.User

fun UserDto.toDomain(): User {
    return User(
        id = id,
        name = name,
        username = username,
        email = email,
        address = address.toDomain(),
        phone = phone,
        website = website,
        company = company.toDomain()
    )
}

fun AddressDto.toDomain(): Address {
    return Address(
        street = street,
        suite = suite,
        city = city,
        zipcode = zipcode,
        geo = geo.toDomain()
    )
}

fun GeoDto.toDomain(): Geo {
    return Geo(
        lat = lat,
        lng = lng
    )
}

fun CompanyDto.toDomain(): Company {
    return Company(
        name = name,
        catchPhrase = catchPhrase,
        bs = bs
    )
}
